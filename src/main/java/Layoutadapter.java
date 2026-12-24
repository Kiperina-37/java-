import java.awt.*;
   import javax.swing.*;

//LayoutManager2的空实现，自定义布局时只重写用到的方法
public abstract class Layoutadapter implements LayoutManager2
  {
    @Override
    public void addLayoutComponent(String name, Component comp)
     {
    }
    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return null;
    }
     @Override
    public Dimension minimumLayoutSize(Container parent) {
           return null;
    }
    @Override
      public Dimension maximumLayoutSize(Container target) {
          return null;
    }
    @Override
       public float getLayoutAlignmentX(Container target) {
        return 0;
    }
    @Override
   public float getLayoutAlignmentY(Container target) {
        return 0;
      }
      @Override
    public void invalidateLayout(Container target) {
       }
}
