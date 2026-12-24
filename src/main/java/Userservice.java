//登录结果，user和msg只会有一个有值
record Loginresult(User user,String msg){}

//登录和改密的流程，UI只负责取值和提示
public class Userservice {
    private final Userdao dao=new Userdao();
    //账号密码和角色一起校验，失败返回提示，成功返回用户
    public Loginresult login(String username,String password,String wantRole)
    {
       User u=dao.login(username,password);
       if(u==null) return new Loginresult(null,"用户名或密码错误");
       if(!wantRole.equals(u.getRole()))
          return new Loginresult(null,"角色不匹配，你是 "+u.getRole());
       return new Loginresult(u,null);
    }
    //校验原密码和两次新密码，返回错误提示，通过返回null
    public String check(String username,String oldPwd,String newPwd,String confirm)
    {
       if(oldPwd.isEmpty()) return "请输入原密码";
       if(dao.login(username,oldPwd)==null) return "原密码错误";
       if(newPwd.isEmpty()) return "请输入新密码";
       if(!newPwd.equals(confirm)) return "两次新密码不一致";
       return null;
    }
    //校验后改密码，返回错误提示，成功返回null
    public String change(int id,String username,String oldPwd,String newPwd,String confirm)
    {
       String err=check(username,oldPwd,newPwd,confirm);
       if(err!=null) return err;
       return dao.changePassword(id,newPwd)?null:"密码修改失败";
    }
}
