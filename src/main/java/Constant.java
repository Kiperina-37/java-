import java.awt.*;
import javax.swing.*;
//封装一些常用的常量，人性化
public class Constant {
      public enum constant{
        CENTER(SwingConstants.CENTER, "居中"), 
        TOP(SwingConstants.TOP,"顶部"),  
        LEFT(SwingConstants.LEFT,  "左"),  
        BOTTOM(SwingConstants.BOTTOM,"底部"),  
        RIGHT(SwingConstants.RIGHT, "右"), 
           LEADING(SwingConstants.LEADING,"起始边"), 
        TRAILING(SwingConstants.TRAILING,  "结束边");
           private int code;
           private String label;
        constant(int code, String label){
           this.code= code;
           this.label =label;
         }
         //通过传入的字符串，得到目标常量的代码
        static int set(String str){
            for(constant s:values()){
                if(s.label.equals(str)){
                       return s.code;
                   }

           }
            return SwingConstants.CENTER;
        }

      }
}
