import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//程序入口，登录界面
public class Main extends Frame {
    //启动登录窗口
    public static void main(String[] args)
     {
       new Main();
    }
    //搭背景分层，摆上标题、用户名、密码、角色和登录注册按钮
    Main(){
        super("校园食堂外卖点餐推荐系统 - 登录",900,600,true,2);
        Layer layer=new Layer(this,"测试界面",0.5);
        setContentPane(layer);
        Textfield user=Ui.text(280,36);
        Passwordfield pass=Ui.pass(280,36);
        Combobox role=Ui.combo(280,36,"admin","member");
        Button login=Ui.primary("登 录",new Actionlistener(3),280,42,18);
        Button reg=Ui.link("没有账号？立即注册",new Actionlistener(4),280,30);
        layer.row("title",Ui.title("校园食堂外卖点餐推荐系统"));
        layer.row(1,Ui.lab("用户名"),user);
        layer.row(2,Ui.lab("密  码"),pass);
        layer.row(3,Ui.lab("角  色"),role);
        layer.row("button",login);
        layer.row("register",reg);
        Ui.prop(login,"loginUser",user);
        Ui.prop(login,"loginPass",pass);
        Ui.prop(login,"loginRole",role);
        validate();
    }
}
