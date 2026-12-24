import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

//对java标签封装，便于重用
  public class Label extends JLabel
   {
   Label()
   {
    }
    //标签文字，字体颜色，背景颜色，字体名字，字体位置，字体样式，字体大小，标签大小，不透明，是否要边框，边框颜色，边框粗细
    Label(String text,String color1, String color2,  String name,  String poistion, int code,  int size,  int x,int y, boolean op,boolean op_border,  String color_border,  int xp){
         super(text);
        setFont(Fonts.of(name, code, size));
        setPreferredSize(new Dimension(x, y));
        setOpaque(op);
        setBackground(Colour.Colourset.set(color2).tocolor());
        setForeground(Colour.Colourset.set(color1).tocolor());
        if(op_border){
           setBorder(new LineBorder(Colour.Colourset.set(color_border).tocolor(), xp));
         }
       setHorizontalAlignment(Constant.constant.set(poistion));
     }
 }
