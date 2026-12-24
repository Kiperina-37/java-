import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;

//组件工厂，把常用的标签按钮输入框直接造好
public class Ui {
    private Ui()
    {
     }
    public static final String FONT="Microsoft YaHei UI";
    //设置组件首选大小并返回
    public static <T extends JComponent> T size(T c,int w,int h)
     {
        c.setPreferredSize(new Dimension(w,h));
        return c;
     }
    //给组件挂一个key-value属性，用来配对组件
    public static <T extends JComponent> T prop(T c,String k,Object v)
     {
       c.putClientProperty(k,v);
       return c;
    }
    public static <T extends JComponent> T area(T c,String k)
    {
       return prop(c,"area",k);
     }
    public static <T extends JComponent> T card(T c,String k)
     {
       return prop(c,"card",k);
    }
    //文字，前景色，背景色，对齐，样式，字号，宽，高
    public static Label label(String s,String fg,String bg,String align,int style,int size,int w,int h){
        return new Label(s,fg,bg,FONT,align,style,size,w,h,true,false,"白",0);
    }
    public static Label label(String s)
     {
       return label(s,"次文字","窗口背景","左",0,14,80,34);
    }
    public static Label label(String s,int w,int h)
     {
       return label(s,"次文字","窗口背景","左",0,14,w,h);
    }
    public static Label label(String s,int w,int h,String align)
     {
        return label(s,"次文字","窗口背景",align,0,14,w,h);
     }
    //登录页大标题，按字数自动算宽度，防止截断
    public static Label title(String s) {
       int w=Math.max(320,s.length()*29+40);
       return label(s,"白","主强调色","居中",1,28,w,50);
     }
    public static Label lab(String s)
     {
       return label(s,"白","主强调色","居中",0,16,90,36);
    }
    public static Label brand(String s)
     {
       return label(s,"主强调色","卡片背景","左",1,18,260,56);
    }
    public static Label user(String s)
    {
       return label(s,"次文字","卡片背景","右",0,14,380,56);
     }
    //文字，前景色，背景色，对齐，样式，字号，宽，高，监听器
    public static Button button(String s,String fg,String bg,String align,int style,int size,int w,int h,ActionListener a){
        Button b=new Button(s,fg,bg,FONT,align,style,size,w,h,true,true);
        if(a!=null) b.addActionListener(a);
        return b;
    }
    public static Button button(String s,ActionListener a)
     {
       return button(s,"主文字","卡片背景","居中",0,14,84,34,a);
    }
    public static Button button(String s,ActionListener a,int w,int h)
     {
       return button(s,"主文字","卡片背景","居中",0,14,w,h,a);
    }
    public static Button primary(String s,ActionListener a,int w,int h,int size) {
        return button(s,"白","主强调色","居中",1,size,w,h,a);
    }
    public static Button plain(String s,ActionListener a,int w,int h)
     {
       return button(s,"主文字","窗口背景","居中",0,14,w,h,a);
    }
    public static Button link(String s,ActionListener a,int w,int h)
    {
       return button(s,"主强调色","白","居中",0,13,w,h,a);
     }
    //左侧菜单按钮，靠左对齐
    public static Button menu(String s,int w,int h,int size){
        Button b=button(s,"次文字","卡片背景","左",0,size,w,h,null);
        b.setMaximumSize(new Dimension(w,h));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        return b;
    }
    public static Panel bar()
     {
        return bar(FlowLayout.LEFT,8);
     }
    public static Panel bar(int align,int gap){
        Panel p=new Panel(new FlowLayout(align,gap,6));
        p.setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
        return p;
    }
    public static Panel foot(int align)
    {
       Panel p=new Panel(new FlowLayout(align));
       p.setOpaque(false);
       return p;
     }
    //带标题的竖排卡片
    public static Panel box(String title){
        Panel p=new Panel();
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));
        p.setBackground(Colour.Colourset.CARD_BG.tocolor());
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Colour.Colourset.BORDER_LIGHT.tocolor()),
            title,TitledBorder.LEFT,TitledBorder.TOP,Fonts.of(FONT,1,15),Colour.Colourset.ACCENT.tocolor()));
        return p;
    }
    //标签加输入框组成一行
    public static Panel row(String label,int w,JComponent field){
        Panel r=new Panel(new FlowLayout(FlowLayout.LEFT,8,3));
        r.setOpaque(false);
        r.add(label(label,"次文字","卡片背景","左",0,14,80,32));
        size(field,w,32);
        r.add(field);
        return r;
    }
    public static Textfield text(int w,int h)
     {
        return size(new Textfield(20,""),w,h);
     }
    public static Passwordfield pass(int w,int h)
     {
        return size(new Passwordfield(20,""),w,h);
     }
    public static Combobox combo(Object[] items,int w,int h)
     {
       return size(new Combobox(items),w,h);
    }
    public static Combobox combo(int w,int h,String... items) {
       return combo(items,w,h);
     }
    //给表格设数据并套用统一样式
    public static void model(JTable t,String[] cols,Object[][] data)
    {
       t.setModel(Tablestyle.model(cols,data));
       Tablestyle.style(t);
     }
    public static void model(JTable t,String[] cols,Object[][] data,int... widths)
     {
       model(t,cols,data);
       Tablestyle.widths(t,widths);
    }
    //取表格选中行第一列的编号，没选中返回-1
    public static int id(JTable t){
        int r=t.getSelectedRow();
        if(r<0) return -1;
        Object v=t.getValueAt(r,0);
        return v instanceof Number?((Number)v).intValue():-1;
    }
    public static String nz(String s)
    {
       return s==null?"":s;
     }
    public static String blank(String s) {
        return s==null?"":s.trim();
    }
    //判断字符串是不是整数
    public static boolean isInt(String s)
    {
        try{ Integer.parseInt(s.trim()); return true; }
        catch(Exception e){ return false; }
    }
    //把字符串转成整数，空或非法返回null
    public static Integer integer(String s)
     {
        try{
            String t=s.trim();
            return t.isEmpty()?null:Integer.parseInt(t);
        }catch(Exception e){ return null; }
     }
}
