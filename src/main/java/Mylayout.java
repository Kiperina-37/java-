import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.util.List;

//自定义布局，按code分几种排法，组件用row属性分组
public class Mylayout extends Layoutadapter{
    private int code;
    private List<Component> list=new ArrayList<>();
    Mylayout()
     {
     }
    //传入布局方式代码
    Mylayout(int code)
    {
       this.code=code;
     }
    @Override
    public void addLayoutComponent(Component comp,Object constraints){
        if(list.contains(comp)) list.remove(comp);
        list.add(comp);
    }
    @Override
    public void removeLayoutComponent(Component comp)
    {
       list.remove(comp);
     }
    @Override
    public Dimension preferredLayoutSize(Container parent)
    {
       return new Dimension(0,0);
     }
    @Override
    public Dimension minimumLayoutSize(Container parent)
     {
        return new Dimension(0,0);
     }
    //按row属性把组件分成若干行，没有row的自己单独一行
    private List<List<Component>> rows(){
        List<List<Component>> rows=new ArrayList<>();
        List<Object> keys=new ArrayList<>();
        for(Component c:list){
            Object key=(c instanceof JComponent)?((JComponent)c).getClientProperty("row"):null;
            if(key==null) key=c;
            int idx=keys.indexOf(key);
            if(idx<0)
             {
               List<Component> g=new ArrayList<>();
               g.add(c);
               rows.add(g);
               keys.add(key);
            }
            else rows.get(idx).add(c);
        }
        return rows;
    }
    @Override
    //根据code排布组件：1居中分行，2顶栏加菜单加内容，4表单左对齐分行
    public void layoutContainer(Container parent){
        int w=parent.getWidth(),h=parent.getHeight();
        switch(code){
            case 1:{
                List<List<Component>> rs=rows();
                int rowGap=16,inGap=10;
                int[] rh=new int[rs.size()],rw=new int[rs.size()];
                int totalH=0;
                for(int i=0;i<rs.size();i++){
                    List<Component> g=rs.get(i);
                    int maxH=0,sumW=0;
                    for(Component c:g)
                     {
                       Dimension d=c.getPreferredSize();
                       maxH=Math.max(maxH,d.height);
                       sumW+=d.width;
                    }
                    sumW+=inGap*(g.size()-1);
                    rh[i]=maxH;
                    rw[i]=sumW;
                    totalH+=maxH;
                }
                if(rs.size()>1) totalH+=rowGap*(rs.size()-1);
                int y=(h-totalH)/2;
                for(int i=0;i<rs.size();i++){
                    List<Component> g=rs.get(i);
                    int x=(w-rw[i])/2;
                    for(Component c:g){
                        Dimension d=c.getPreferredSize();
                        c.setBounds(x,y+(rh[i]-d.height)/2,d.width,d.height);
                        x+=d.width+inGap;
                    }
                    y+=rh[i]+rowGap;
                }
                break;
            }
            case 2:{
                Component top=null,nav=null,content=null;
                for(Component c:list){
                    Object a=(c instanceof JComponent)?((JComponent)c).getClientProperty("area"):null;
                    if("top".equals(a)) top=c;
                    else if("nav".equals(a)) nav=c;
                    else if("content".equals(a)) content=c;
                }
                int topH=top==null?0:top.getPreferredSize().height;
                int navW=nav==null?0:nav.getPreferredSize().width;
                if(top!=null) top.setBounds(0,0,w,topH);
                if(nav!=null) nav.setBounds(0,topH,navW,Math.max(0,h-topH));
                if(content!=null) content.setBounds(navW,topH,Math.max(0,w-navW),Math.max(0,h-topH));
                break;
            }
            case 4:{
                int padX=24,padY=20,rowGap=12,inGap=12;
                int y=padY;
                for(List<Component> g:rows()){
                    int maxH=0;
                    for(Component c:g) maxH=Math.max(maxH,c.getPreferredSize().height);
                    int x=padX;
                    for(Component c:g){
                        Dimension d=c.getPreferredSize();
                        c.setBounds(x,y+(maxH-d.height)/2,d.width,Math.max(maxH,d.height));
                        x+=d.width+inGap;
                    }
                    y+=maxH+rowGap;
                }
                break;
            }
        }
    }
}
