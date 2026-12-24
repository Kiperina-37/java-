import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.List;

//会员的找外卖页面，多条件筛选菜品
public class Findpanel extends Panel
{
    private final Mainframe host;
    private final Dishdao dao=new Dishdao();
    private final Combobox category=new Combobox(new Object[]{"","荤菜","素菜","主食","饮品","甜点"});
    private final Textfield minPrice=new Textfield(6,"");
    private final Textfield maxPrice=new Textfield(6,"");
    private final Combobox taste=new Combobox(new Object[]{"","辣","微辣","不辣","甜","清淡"});
    private final Combobox stall=new Combobox(new Object[]{""});
    private final JTable table=new JTable();

    //传入主窗口，搭筛选栏和菜品表格，双击行看详情
    Findpanel(Mainframe host)
    {
       this.host=host;
       setLayout(new BorderLayout(6,6));
       setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
       setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
       refreshStalls();
       addComponentListener(new ComponentAdapter()
       {
          public void componentShown(ComponentEvent e)
          {
             refreshStalls();
          }
       });
       add(buildTop(),BorderLayout.NORTH);
       Tablestyle.style(table);
       table.addMouseListener(new MouseAdapter()
       {
          public void mouseClicked(MouseEvent e)
          {
             if(e.getClickCount()==2) showDetail();
          }
       });
       add(new JScrollPane(table),BorderLayout.CENTER);
       Panel foot=Ui.foot(FlowLayout.RIGHT);
       foot.add(Ui.primary("查看详情",e->showDetail(),100,34,14));
       add(foot,BorderLayout.SOUTH);
       reload(dao.findAll());
    }

    //顶部放类别、价格、口味、窗口筛选和按钮
    private Panel buildTop()
    {
       Panel bar=Ui.bar(FlowLayout.LEFT,6);
       Ui.size(category,80,32);
       Ui.size(taste,100,32);
       Ui.size(minPrice,54,32);
       Ui.size(maxPrice,54,32);
       Ui.size(stall,100,32);
       bar.add(Ui.label("类别",36,32));
       bar.add(category);
       bar.add(Ui.label("价格",36,32));
       bar.add(minPrice);
       bar.add(Ui.label("-",12,32,"居中"));
       bar.add(maxPrice);
       bar.add(Ui.label("口味",36,32));
       bar.add(taste);
       bar.add(Ui.label("窗口",36,32));
       bar.add(stall);
       bar.add(Ui.button("筛 选",e->doFilter(),80,34));
       bar.add(Ui.button("重 置",e->{ clearFilter(); reload(dao.findAll()); },80,34));
       return bar;
    }

    //从数据库重新读窗口下拉选项，管理员改了窗口能同步
    private void refreshStalls()
    {
       String old=stall.getselect();
       stall.removeAllItems();
       stall.add("");
       for(String s:dao.findStalls()) stall.add(s);
       if(old!=null) stall.setSelectedItem(old);
       if(stall.getSelectedIndex()<0) stall.setSelectedIndex(0);
    }

    //清空筛选条件
    private void clearFilter()
    {
       category.setindex(0);
       taste.setindex(0);
       minPrice.setstr("");
       maxPrice.setstr("");
       stall.setindex(0);
    }

    //按当前条件查数据库并刷新表格
    private void doFilter()
    {
       reload(dao.filter(Ui.blank(category.getselect()),Ui.integer(minPrice.getstr()),
           Ui.integer(maxPrice.getstr()),Ui.blank(taste.getselect()),Ui.blank(stall.getselect())));
    }

    //把菜品列表填进表格
    private void reload(List<Dish> list)
    {
       String[] cols={"编号","菜名","类别","价格","口味","窗口","销量","简介"};
       Object[][] data=new Object[list.size()][cols.length];
       for(int i=0;i<list.size();i++)
       {
          Dish p=list.get(i);
          data[i][0]=p.getId();
          data[i][1]=p.getName();
          data[i][2]=p.getCategory();
          data[i][3]=p.getPrice();
          data[i][4]=p.getTaste();
          data[i][5]=p.getStall();
          data[i][6]=p.getSales()==null?"":p.getSales();
          data[i][7]=p.getIntro()==null?"":p.getIntro();
       }
       Ui.model(table,cols,data);
    }

    //弹出只读的菜品详情对话框
    private void showDetail()
    {
       int id=Ui.id(table);
       if(id<0)
       {
          Msgbox.warn(this,"请先选中一行");
          return;
       }
       Dish p=null;
       for(Dish x:dao.findAll()) if(x.getId()==id)
       {
          p=x;
          break;
       }
       if(p==null)
       {
          Msgbox.error(this,"未找到该菜品");
          return;
       }
       Formdialog d=new Formdialog(host,"菜品详情",440,620);
       Dishfields f=new Dishfields();
       f.fill(p);
       f.attach(d,250);
       d.setReadOnly();
       d.showForm();
    }
}
