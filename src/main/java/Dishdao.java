import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//dishes表的数据库操作
@SuppressWarnings({"SqlResolve", "SqlResolveInspection", "SqlNoDataSourceInspection", "SqlDialectInspection", "SqlSourceToSinkFlow", "CallToPrintStackTrace"})
public class Dishdao
{
    //把结果集的一行转成一个菜品对象
    private Dish toDish(ResultSet rs) throws SQLException
    {
       Dish p=new Dish();
       p.setId(rs.getInt("id"));
       p.setName(rs.getString("name"));
       p.setCategory(rs.getString("category"));
       p.setPrice(rs.getInt("price"));
       p.setTaste(rs.getString("taste"));
       p.setStall(rs.getString("stall"));
       int sales=rs.getInt("sales");
       p.setSales(rs.wasNull()?null:sales);
       p.setIntro(rs.getString("intro"));
       return p;
    }

    //查出所有菜品
    public List<Dish> findAll()
    {
       List<Dish> list=new ArrayList<>();
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT * FROM dishes");
          rs=ps.executeQuery();
          while(rs.next()) list.add(toDish(rs));
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return list;
    }

    //查出所有不重复的窗口，给下拉框用
    public List<String> findStalls()
    {
       List<String> list=new ArrayList<>();
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT DISTINCT stall FROM dishes WHERE stall IS NOT NULL AND stall<>'' ORDER BY stall");
          rs=ps.executeQuery();
          while(rs.next()) list.add(rs.getString("stall"));
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return list;
    }

    //新增菜品，编号取最小空缺，保证连续
    public boolean add(Dish p)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       String sql="INSERT INTO dishes(id,name,category,price,taste,stall,sales,intro) VALUES(?,?,?,?,?,?,?,?)";
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement(sql);
          ps.setInt(1,nextId(conn));
          setParams(ps,p,2);
          return ps.executeUpdate()>0;
       }
       catch(SQLException e) { e.printStackTrace(); return false; }
       finally { Dbutil.close(conn,ps); }
    }

    //从1开始找第一个没被占用的编号，补上删除留下的空位
    private int nextId(Connection conn) throws SQLException
    {
       List<Integer> ids=new ArrayList<>();
       try(Statement st=conn.createStatement();
           ResultSet rs=st.executeQuery("SELECT id FROM dishes ORDER BY id"))
       {
          while(rs.next()) ids.add(rs.getInt(1));
       }
       int id=1;
       for(int x:ids) if(x==id) id++; else break;
       return id;
    }

    //按编号修改菜品
    public boolean update(Dish p)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       String sql="UPDATE dishes SET name=?,category=?,price=?,taste=?,stall=?,sales=?,intro=? WHERE id=?";
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement(sql);
          int i=setParams(ps,p,1);
          ps.setInt(i,p.getId());
          return ps.executeUpdate()>0;
       }
       catch(SQLException e) { e.printStackTrace(); return false; }
       finally { Dbutil.close(conn,ps); }
    }

    //从指定位置起按顺序填菜品的7个字段，返回下一个参数位置
    private int setParams(PreparedStatement ps,Dish p,int i) throws SQLException
    {
       ps.setString(i++,p.getName());
       ps.setString(i++,p.getCategory());
       ps.setInt(i++,p.getPrice());
       ps.setString(i++,p.getTaste());
       ps.setString(i++,p.getStall());
       if(p.getSales()==null) ps.setNull(i++,Types.INTEGER); else ps.setInt(i++,p.getSales());
       ps.setString(i++,p.getIntro());
       return i;
    }

    //按编号删除菜品，并把后面的编号前移补齐，保持连续
    public boolean delete(int id)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       try
       {
          conn=Dbutil.getConnection();
          conn.setAutoCommit(false);
          ps=conn.prepareStatement("DELETE FROM dishes WHERE id=?");
          ps.setInt(1,id);
          int n=ps.executeUpdate();
          if(n>0) compact(conn,id);
          conn.commit();
          if(n>0) resetAuto(conn);
          return n>0;
       }
       catch(SQLException e)
       {
          try { if(conn!=null) conn.rollback(); } catch(SQLException ignored){}
          e.printStackTrace();
          return false;
       }
       finally { Dbutil.close(conn,ps); }
    }

    //删除后把空位之后的编号逐个减一
    private void compact(Connection conn,int id) throws SQLException
    {
       List<Integer> ids=new ArrayList<>();
       try(Statement st=conn.createStatement();
           ResultSet rs=st.executeQuery("SELECT id FROM dishes WHERE id>"+id+" ORDER BY id"))
       {
          while(rs.next()) ids.add(rs.getInt(1));
       }
       try(PreparedStatement ps=conn.prepareStatement("UPDATE dishes SET id=? WHERE id=?"))
       {
          for(int x:ids)
          {
             ps.setInt(1,x-1);
             ps.setInt(2,x);
             ps.executeUpdate();
          }
       }
    }

    //重置自增，与最大编号衔接
    private void resetAuto(Connection conn)
    {
       try(Statement st=conn.createStatement();
           ResultSet rs=st.executeQuery("SELECT MAX(id) FROM dishes"))
       {
          int max=rs.next()?rs.getInt(1):0;
          st.executeUpdate("ALTER TABLE dishes AUTO_INCREMENT="+(max+1));
       }
       catch(SQLException e) { e.printStackTrace(); }
    }

    //按菜名模糊查询
    public List<Dish> findByName(String name)
    {
       List<Dish> list=new ArrayList<>();
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT * FROM dishes WHERE name LIKE ?");
          ps.setString(1,"%"+name+"%");
          rs=ps.executeQuery();
          while(rs.next()) list.add(toDish(rs));
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return list;
    }

    //按价格或销量排序，字段白名单防止拼接非法列名
    public List<Dish> sortBy(String field,boolean asc)
    {
       List<Dish> list=new ArrayList<>();
       String f=("price".equals(field)||"sales".equals(field))?field:"price";
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT * FROM dishes ORDER BY "+f+(asc?"":" DESC"));
          rs=ps.executeQuery();
          while(rs.next()) list.add(toDish(rs));
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return list;
    }

    //按类别、价格区间、口味、窗口组合筛选
    public List<Dish> filter(String category,Integer minPrice,Integer maxPrice,String taste,String stall)
    {
       List<Dish> list=new ArrayList<>();
       StringBuilder sql=new StringBuilder("SELECT * FROM dishes WHERE 1=1");
       if(category!=null&&!category.isEmpty()) sql.append(" AND category=?");
       if(minPrice!=null) sql.append(" AND price>=?");
       if(maxPrice!=null) sql.append(" AND price<=?");
       if(taste!=null&&!taste.isEmpty()) sql.append(" AND taste=?");
       if(stall!=null&&!stall.isEmpty()) sql.append(" AND stall=?");
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement(sql.toString());
          int i=1;
          if(category!=null&&!category.isEmpty()) ps.setString(i++,category);
          if(minPrice!=null) ps.setInt(i++,minPrice);
          if(maxPrice!=null) ps.setInt(i++,maxPrice);
          if(taste!=null&&!taste.isEmpty()) ps.setString(i++,taste);
          if(stall!=null&&!stall.isEmpty()) ps.setString(i,stall);
          rs=ps.executeQuery();
          while(rs.next()) list.add(toDish(rs));
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return list;
    }

    //按类别或口味分组统计数量
    public String countBy(String field)
    {
       String f=("category".equals(field)||"taste".equals(field))?field:"category";
       StringBuilder out=new StringBuilder();
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT "+f+", COUNT(*) AS cnt FROM dishes GROUP BY "+f);
          rs=ps.executeQuery();
          while(rs.next())
          {
             out.append(rs.getString(f)).append("=").append(rs.getInt("cnt")).append("\n");
          }
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return out.toString();
    }
}
