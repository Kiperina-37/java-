 import javax.swing.*;

//对java密码框封装，便于重用
public class Passwordfield extends JPasswordField{
     private String text;
    Passwordfield()
    {
     }

    //列数，初始文字
    Passwordfield(int num,String text){
        super(text,num);
        this.text =text;
   }
    //得到密码框里的文字
    public String getstr(){
        text= this.getText();
        return text;
    }
    //设置密码框里的文字
    public void setstr(String str)
     {
        this.setText(str);
        this.text = str;
    }
}
