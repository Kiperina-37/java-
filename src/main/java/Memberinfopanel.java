import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

//会员的我的饮食档案页面，左边改偏好，右边暖心驿站
public class Memberinfopanel extends Panel
{
    private final Mainframe host;
    private final Preferencedao dao=new Preferencedao();
    private final Prefields f=new Prefields();
    private Preference mine;
    private final Label clock=Ui.label("","次文字","卡片背景","左",0,15,460,34);
    private final Label greet=Ui.label("","主强调色","卡片背景","左",1,20,460,44);
    private final Label warm=Ui.label("","主文字","卡片背景","左",0,15,560,40);
    private String lastPeriod="";

    //传入主窗口，搭双栏和保存按钮
    Memberinfopanel(Mainframe host)
    {
       this.host=host;
       setLayout(new BorderLayout(8,8));
       setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
       setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
       Panel left=Ui.box("点餐偏好");
       f.attach(left,135);
       left.setPreferredSize(new Dimension(250,0));
       Panel cols=new Panel(new BorderLayout(16,0));
       cols.setOpaque(false);
       cols.setBorder(BorderFactory.createEmptyBorder(0,18,0,0));
       cols.add(left,BorderLayout.WEST);
       cols.add(buildWarmStation(),BorderLayout.CENTER);
       add(cols,BorderLayout.CENTER);
       Panel foot=Ui.foot(FlowLayout.CENTER);
       foot.add(Ui.primary("保 存 修 改",e->save(),160,40,15));
       add(foot,BorderLayout.SOUTH);
       load();
    }

    //暖心驿站：实时时间、问候语、暖心文案和两张自适应图片
    private Panel buildWarmStation()
    {
       Panel right=Ui.box("暖心驿站");
       right.add(clock);
       right.add(greet);
       right.add(warm);
       right.add(Box.createVerticalStrut(8));
       Panel imgs=new Panel(new GridLayout(1,2,10,0));
       imgs.setOpaque(false);
       Mypicture a=new Mypicture("日常3",1.0,true);
       Mypicture b=new Mypicture("日常4",1.0,true);
       Ui.size(a,280,280);
       Ui.size(b,280,280);
       a.setBackground(Colour.Colourset.CARD_BG.tocolor());
       b.setBackground(Colour.Colourset.CARD_BG.tocolor());
       imgs.add(a);
       imgs.add(b);
       Panel pic=new Panel(new FlowLayout(FlowLayout.CENTER,0,0));
       pic.setOpaque(false);
       pic.add(imgs);
       right.add(pic);
       //按卡片可用宽高算正方形边长，两张图等比一起缩放
       Runnable fit=()->
       {
          int w=right.getWidth()-12;
          int h=getHeight()-170;
          if(w<80||h<80) return;
          int side=Math.min((w-10)/2,h);
          if(Math.abs(side-a.getPreferredSize().width)>2)
          {
             Ui.size(a,side,side);
             Ui.size(b,side,side);
             imgs.setPreferredSize(new Dimension(side*2+10,side));
             imgs.revalidate();
             right.revalidate();
          }
       };
       right.addComponentListener(new ComponentAdapter()
       {
          public void componentResized(ComponentEvent e)
          {
             fit.run();
          }
       });
       refreshWarm();
       new Timer(1000,e->refreshWarm()).start();
       addComponentListener(new ComponentAdapter()
       {
          public void componentResized(ComponentEvent e)
          {
             fit.run();
          }
          public void componentShown(ComponentEvent e)
          {
             refreshWarm();
             fit.run();
          }
       });
       return right;
    }

    //每秒刷时钟，只有时段变了才重新问候和换暖心语
    private void refreshWarm()
    {
       LocalDateTime now=LocalDateTime.now();
       clock.setText(now.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日  HH:mm:ss")));
       String period=Warmtext.greeting(now.toLocalTime());
       if(!period.equals(lastPeriod))
       {
          lastPeriod=period;
          greet.setText(period+"，"+host.username+"！");
          warm.setText(Warmtext.text(now.toLocalTime()));
       }
    }

    //从数据库读出当前用户的偏好填进表单
    private void load()
    {
       mine=dao.findByUserId(host.userId);
       if(mine!=null) f.fill(mine);
    }

    //校验后保存偏好到数据库
    private void save()
    {
       String err=f.validate();
       if(err!=null)
       {
          Msgbox.warn(this,err);
          return;
       }
       Preference p=mine==null?new Preference():mine;
       f.read(p);
       p.setUserId(host.userId);
       boolean ok=mine==null?dao.add(p):dao.update(p);
       if(ok)
       {
          Msgbox.info(this,"保存成功");
          load();
       }
       else Msgbox.error(this,"保存失败");
    }
}
