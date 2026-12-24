import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//对分层面板封装，底层放背景图，上层放表单
public class Layer extends JLayeredPane {
    private final Mypicture bg;
    private final Panel form;
    //传入主窗口，图片名字，透明度，背景和内容一起跟着窗口缩放
    Layer(Window w,String pic,double alpha){
        bg=new Mypicture(pic,alpha);
        bg.setOpaque(true);
        form=new Panel(new Mylayout(1));
        form.setOpaque(false);
        add(bg,DEFAULT_LAYER);
        add(form,PALETTE_LAYER);
        addComponentListener(new ComponentAdapter(){
            public void componentResized(ComponentEvent e)
             {
                fit();
             }
        });
        fit(w.getWidth(),w.getHeight());
    }
    public Panel form() {
        return form;
    }
    //按同一个key把组件分成一行加到表单层
    public void row(Object key,JComponent... cs){
        for(JComponent c:cs) {
           c.putClientProperty("row",key);
           form.add(c);
        }
    }
    public void fit() {
        fit(getWidth(),getHeight());
    }
    //让背景层和表单层铺满整个分层面板
    private void fit(int w,int h){
        bg.setBounds(0,0,w,h);
        form.setBounds(0,0,w,h);
        form.revalidate(); form.repaint();
    }
}
