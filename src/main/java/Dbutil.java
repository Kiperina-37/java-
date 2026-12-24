import java.sql.*;
//SQL设置
public class Dbutil
{
      private static final String URL = 
            "jdbc:mysql://localhost:3306/dating_system?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai";
    private static final String USER = "root";
   private static final String PASSWORD = "12345678";
    private Dbutil()
    {
     }

       public static Connection getConnection() throws SQLException
         {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    //关闭逻辑，链接，参数状态，返回
   public static void close(Connection conn, PreparedStatement ps, ResultSet rs)
     {
       try { if(rs!=null) rs.close(); } catch(SQLException e){}

        try { if(ps!=null) ps.close(); } catch(SQLException e){}
        try { if(conn!=null) conn.close(); } catch(SQLException e){}
    }
    //关闭逻辑，链接，参数状态
    public static void close(Connection conn, PreparedStatement ps) {
         close(conn, ps,  null);
   }

}
