import java.awt.*;
import javax.swing.*;
//字体封装名称，样式，大小
public class Fonts {
    public enum Fontname{
          YAHEI("Microsoft YaHei"),
        YAHEI_UI("Microsoft YaHei UI");
        private String str;
        Fontname(String str)
         {
           this.str = str;
         }
        //根据传入的字符串得到目标字体的名字
         static Fontname get(String str){
            for(Fontname s:values()){
                if(s.str.equals(str)){
                    return s;
                  }

           }
            return YAHEI;
        }
        //得到当前Fontname选中字体的字符串
        public String value(){
             return str;
        }
    }

    public enum Fontcode{
        PLAIN(0), BOLD(1), ITALIC(2), BOLD_ITALIC(3);
        private int num;
        Fontcode (int num)
        {
               this.num = num;
        }
        //通过数字的到字体样式
        static Fontcode get(int num){
            for(Fontcode s:values()){
                if(s.num==num){
                       return s;
                }
            }

              return PLAIN;
          }
          //得到当前Fontcode选中字体的代码
       public int value()
        {
            return num;
        }
    }
   public enum Fontsize{
       SMALL(12), 
        LABEL(13),
        BODY(14), 
        INPUT(15), 
          SUBTITLE(16), 
        TITLE(20),
       DISPLAY(28);
        private int num;
        Fontsize(int num)
          {
            this.num =num;
        }
        //通过数字得到字体大小
        static Fontsize get(int num){
            for(Fontsize s:values()){
                if(s.num==num)
                  {
                    return s;
                }
            }
            return SMALL;
        }
       //得到当前Fontsize选中字体的代码
        public int value()
        {
            return num;
         }
    }
    //根据传入的名字，代码，数字的到对应java的字体对象
   public static Font of(String name, int code, int size){
          return new Font(Fontname.get(name).value(), Fontcode.get(code).value(),  size);
     }
   }
