import java.awt.*;
  import javax.swing.*;

//对java面板封装，加入组件后自动刷新重绘
public class Panel extends JPanel
  {
   Panel() {
   }
       Panel(int num){
        super();
    }
   Panel(LayoutManager layout)
   {
        super(layout);
    }
    //每次加完组件都刷新布局并重画，避免界面不更新
    protected void addImpl(Component comp, Object constrains,int index){
          super.addImpl(comp,constrains, index);
        revalidate();
        repaint();
    }

 }
