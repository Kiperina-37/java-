import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

//对动作监听器封装，用code分流不同按钮的点击逻辑
public class Actionlistener implements ActionListener {
    private int code=0;
    //传入功能代码，点击时switch到对应的处理
    Actionlistener(int code)
    {
       this.code=code;
     }
    //按code分流，3是登录，4是注册
    public void actionPerformed(ActionEvent e){
        switch(code){
            //登录：从按钮上取输入框，交给Userservice校验账号密码和角色
            case 3:{
                Object src=e.getSource();
                if(src instanceof JButton btn){
                    JTextField uf=(JTextField)btn.getClientProperty("loginUser");
                    JPasswordField pf=(JPasswordField)btn.getClientProperty("loginPass");
                    JComboBox role=(JComboBox)btn.getClientProperty("loginRole");
                    if(uf==null||pf==null||role==null) break;
                    String wantRole=role.getSelectedItem()==null?"":role.getSelectedItem().toString();
                    Loginresult r=new Userservice().login(uf.getText(),new String(pf.getPassword()),wantRole);
                    if(r.msg()!=null) Msgbox.error(btn,r.msg());
                    else{
                        User u=r.user();
                        java.awt.Window win=SwingUtilities.getWindowAncestor(btn);
                        if(win!=null) win.dispose();
                        new Mainframe(u.getId(),u.getRole(),u.getUsername());
                    }
                }
                break;
            }
            //注册：弹表单检查用户名密码，写进users表
            case 4:{
                Object src=e.getSource();
                if(src instanceof JButton btn){
                    java.awt.Window win=SwingUtilities.getWindowAncestor(btn);
                    Formdialog d=new Formdialog(win,"注册会员",400,280);
                    Textfield u=d.text("用户名",250);
                    Passwordfield p1=d.pass("密 码",250);
                    Passwordfield p2=d.pass("确认密码",250);
                    d.setValidator(()->{
                        if(u.getstr().trim().isEmpty()) return "用户名不能为空";
                        if(new Userdao().findIdByUsername(u.getstr().trim())>=0) return "用户名已存在";
                        if(p1.getstr().isEmpty()) return "密码不能为空";
                        if(!p1.getstr().equals(p2.getstr())) return "两次密码不一致";
                        return null;
                    });
                    d.setOnConfirm(()->{
                        boolean ok=new Userdao().register(u.getstr().trim(),p1.getstr());
                        if(ok) Msgbox.info(btn,"注册成功，请登录");
                        else Msgbox.error(btn,"注册失败");
                    });
                    d.showForm();
                }
                break;
            }
        }
    }
}
