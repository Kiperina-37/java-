import java.awt.*;
import javax.swing.*;
//对java按钮封装，便于重用
public class Button extends JButton
 {
    Button()
    {
     }
     //按钮上的文体，字体颜色，按钮颜色，字体名字，字体位置，字体样式，字体大小，按钮大小，可见性，使能状态
    Button(String text, String color1,String color2, String name,String position, int code, int size, int x, int y, boolean op,  boolean state){
        super(text);
        setFont(Fonts.of(name,code, size));
        setPreferredSize(new Dimension(x,  y));
       setOpaque(op);
       setBackground(Colour.Colourset.set(color2).tocolor());
        setForeground(Colour.Colourset.set(color1).tocolor());
        setHorizontalAlignment(Constant.constant.set(position));
        setEnabled(state);
    }

}
