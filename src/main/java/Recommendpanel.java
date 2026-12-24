import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//会员的菜品推荐页面，按偏好给所有菜品打分排序
public class Recommendpanel extends Panel
{
    private final Mainframe host;
    private final Dishdao dao=new Dishdao();
    private final Preferencedao pdao=new Preferencedao();
    private final JTable table=new JTable();

    //传入主窗口，顶部放推荐按钮，中间放结果表格
    Recommendpanel(Mainframe host)
    {
       this.host=host;
       setLayout(new BorderLayout(6,6));
       setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
       setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
       Panel top=Ui.bar();
       top.setOpaque(false);
       Label tip=Ui.label("根据我的点餐偏好，从所有菜品里打分推荐","次文字","窗口背景","左",0,14,360,34);
       top.add(Ui.primary("开 始 推 荐",e->doRecommend(),150,36,15));
       top.add(tip);
       add(top,BorderLayout.NORTH);
       Tablestyle.style(table);
       add(new JScrollPane(table),BorderLayout.CENTER);
    }

    //取当前用户偏好，交给Recommendservice打分，按分数降序显示
    private void doRecommend()
    {
       Preference me=pdao.findByUserId(host.userId);
       if(me==null)
       {
          Msgbox.warn(this,"请先在『我的饮食档案』里完善偏好");
          return;
       }
       Object[][] data=new Recommendservice().rank(me,dao.findAll()).toArray(new Object[0][]);
       String[] cols={"编号","菜名","类别","价格","口味","窗口","推荐分","推荐理由"};
       Ui.model(table,cols,data,55,70,50,50,65,70,65,320);
       if(data.length==0) Msgbox.info(this,"暂无可推荐的菜品");
    }
}
