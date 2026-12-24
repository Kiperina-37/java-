import java.awt.Component;
import javax.swing.JOptionPane;

//对java消息框封装，便于重用
public class Msgbox
 {
       private Msgbox()
        {
        }
      //普通提示框
      public static void info(Component parent,String msg){
        JOptionPane.showMessageDialog(parent,msg,  "提示", JOptionPane.INFORMATION_MESSAGE);
    }
    //警告提示框
    public static void warn(Component parent, String msg){
          JOptionPane.showMessageDialog(parent, msg,"注意",  JOptionPane.WARNING_MESSAGE);
    }

      //错误提示框
      public static void error(Component parent,String msg){
        JOptionPane.showMessageDialog(parent, msg,  "错误", JOptionPane.ERROR_MESSAGE);
      }

       //确认框，点确定返回true
       public static boolean confirm(Component parent,  String msg){
        return JOptionPane.showConfirmDialog(parent, msg,"确认", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
       }
}
