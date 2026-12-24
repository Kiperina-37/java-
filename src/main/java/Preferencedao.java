import java.sql.*;

//preferences表的数据库操作，一个用户一条偏好
@SuppressWarnings({"SqlResolve", "SqlResolveInspection", "SqlNoDataSourceInspection", "SqlDialectInspection"})
public class Preferencedao
{
    //把结果集的一行转成一个偏好对象
    private Preference toPreference(ResultSet rs) throws SQLException
    {
       Preference p=new Preference();
       p.setId(rs.getInt("id"));
       p.setUserId(rs.getInt("user_id"));
       p.setWantCategory(rs.getString("want_category"));
       int min=rs.getInt("want_min_price");
       p.setWantMinPrice(rs.wasNull()?null:min);
       int max=rs.getInt("want_max_price");
       p.setWantMaxPrice(rs.wasNull()?null:max);
       p.setWantTaste(rs.getString("want_taste"));
       p.setWantStall(rs.getString("want_stall"));
       return p;
    }

    //按用户编号查偏好，没有返回null
    public Preference findByUserId(int userId)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement("SELECT * FROM preferences WHERE user_id=?");
          ps.setInt(1,userId);
          rs=ps.executeQuery();
          if(rs.next()) return toPreference(rs);
       }
       catch(SQLException e) { e.printStackTrace(); }
       finally { Dbutil.close(conn,ps,rs); }
       return null;
    }

    //新增用户偏好
    public boolean add(Preference p)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       String sql="INSERT INTO preferences(user_id,want_category,want_min_price,want_max_price,want_taste,want_stall) VALUES(?,?,?,?,?,?)";
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement(sql);
          ps.setInt(1,p.getUserId());
          setWantParams(ps,p,2);
          return ps.executeUpdate()>0;
       }
       catch(SQLException e) { e.printStackTrace(); return false; }
       finally { Dbutil.close(conn,ps); }
    }

    //按用户编号修改偏好
    public boolean update(Preference p)
    {
       Connection conn=null;
       PreparedStatement ps=null;
       String sql="UPDATE preferences SET want_category=?,want_min_price=?,want_max_price=?,want_taste=?,want_stall=? WHERE user_id=?";
       try
       {
          conn=Dbutil.getConnection();
          ps=conn.prepareStatement(sql);
          int i=setWantParams(ps,p,1);
          ps.setInt(i,p.getUserId());
          return ps.executeUpdate()>0;
       }
       catch(SQLException e) { e.printStackTrace(); return false; }
       finally { Dbutil.close(conn,ps); }
    }

    //从start位置开始填5个偏好字段，返回下一个参数位置
    private int setWantParams(PreparedStatement ps,Preference p,int start) throws SQLException
    {
       int i=start;
       ps.setString(i++,p.getWantCategory());
       if(p.getWantMinPrice()==null) ps.setNull(i++,Types.INTEGER); else ps.setInt(i++,p.getWantMinPrice());
       if(p.getWantMaxPrice()==null) ps.setNull(i++,Types.INTEGER); else ps.setInt(i++,p.getWantMaxPrice());
       ps.setString(i++,p.getWantTaste());
       ps.setString(i++,p.getWantStall());
       return i;
    }
}
