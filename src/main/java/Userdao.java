  import java.sql.*;
//users表的数据库操作
@SuppressWarnings({"SqlResolve","SqlResolveInspection","SqlNoDataSourceInspection","SqlDialectInspection",  "SqlSourceToSinkFlow",  "CallToPrintStackTrace"})
public class Userdao {
   //按用户名和密码查出用户，查不到返回null
   public User login(String username,String password) {
          Connection conn =null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
               conn = Dbutil.getConnection();
               ps= conn.prepareStatement("SELECT id,username,password,role FROM users WHERE username=? AND password=?");
             ps.setString(1, username);
            ps.setString(2,password);
           rs=ps.executeQuery();
               if(rs.next())
                 return new User(rs.getInt("id"),rs.getString("username"),
                     rs.getString("password"),rs.getString("role"));
         } catch(SQLException e)
          {
               e.printStackTrace();
         } finally {
            Dbutil.close(conn, ps, rs);
        }
          return null;
      }
   //新增一个会员账号，角色固定member
   public boolean register(String username,  String password) {
           Connection conn = null;
        PreparedStatement ps= null;
        try
        {
            conn =Dbutil.getConnection();
             ps =conn.prepareStatement("INSERT INTO users(username,password,role) VALUES(?,?,'member')");
              ps.setString(1,  username);
             ps.setString(2, password);
            return ps.executeUpdate() > 0;
        } catch(SQLException e) {
               e.printStackTrace();
            return false;
        } finally {
            Dbutil.close(conn,ps);
           }

    }
    //按编号修改密码
    public boolean changePassword(int id, String newPassword) {
        Connection conn = null;
        PreparedStatement ps= null;
        try
         {
            conn =Dbutil.getConnection();
            ps = conn.prepareStatement("UPDATE users SET password=? WHERE id=?");
            ps.setString(1,newPassword);
            ps.setInt(2,  id);
            return ps.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
             return false;
        } finally {
              Dbutil.close(conn,ps);
        }
    }
    //按用户名找编号，找不到返回-1
    public int findIdByUsername(String username) {
        Connection conn =null;
        PreparedStatement ps = null;
       ResultSet rs = null;
        try {
            conn= Dbutil.getConnection();
            ps = conn.prepareStatement("SELECT id FROM users WHERE username=?");
             ps.setString(1,  username);
            rs =ps.executeQuery();
           if(rs.next()) return rs.getInt("id");
        } catch(SQLException e)
          {
            e.printStackTrace();
        } finally {
            Dbutil.close(conn,  ps, rs);
        }
        return -1;
    }
}
