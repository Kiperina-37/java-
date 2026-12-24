import java.awt.*;
 import javax.swing.*;

//对java文本框封装，便于重用
public class Textfield extends JTextField
{
    private String text;
    Textfield() {
     }

    //列数，初始文字
    Textfield(int num, String text){
        super(text, num);
        this.text = text;
   }
    //得到文本框里的文字
    public String getstr(){
         text =this.getText();
        return text;
   }
     //设置文本框里的文字
     public void setstr(String str){
        this.setText(str);
        this.text = str;
    }

}
