import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.List;

//管理员的菜品管理页面
public class Adminpanel extends Panel {
    private final Mainframe host;
    private final Dishdao dao=new Dishdao();
    private final Textfield search=new Textfield(16,"");
    private final JTable table=new JTable();
    private final Combobox sortBox=new Combobox(new Object[]{"按价格","按销量"});
    private final Combobox orderBox=new Combobox(new Object[]{"升序","降序"});
    private final Combobox statBox=new Combobox(new Object[]{"按类别","按口味"});
    //传入主窗口，初始化查询、表格和底部工具条
    Adminpanel(Mainframe host){
        this.host=host;
        setLayout(new BorderLayout(6,6));
        setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(buildTop(),BorderLayout.NORTH);
        Tablestyle.style(table);
        add(new JScrollPane(table),BorderLayout.CENTER);
        add(buildBottom(),BorderLayout.SOUTH);
        reload(dao.findAll());
    }
    //顶部放菜名搜索和增删改查按钮
    private Panel buildTop(){
        Panel bar=Ui.bar();
        bar.add(Ui.label("搜索菜名","次文字","窗口背景","左",0,14,64,34));
        Ui.size(search,150,34);
        bar.add(search);
        bar.add(Ui.button("查 询",e->doSearch()));
        bar.add(Ui.button("新 增",e->openForm(null)));
        bar.add(Ui.button("删 除",e->doDelete()));
        bar.add(Ui.button("修 改",e->doEdit()));
        bar.add(Ui.button("显示全部",e->reload(dao.findAll()),112,34));
        return bar;
    }
    //底部放排序和统计的下拉框与按钮
    private Panel buildBottom(){
        Panel bar=Ui.bar();
        Ui.size(sortBox,110,32);
        Ui.size(orderBox,90,32);
        Ui.size(statBox,110,32);
        bar.add(Ui.label("排序",36,32));
        bar.add(sortBox);
        bar.add(orderBox);
        bar.add(Ui.button("排 序",e->doSort()));
        bar.add(Box.createHorizontalStrut(24));
        bar.add(Ui.label("统计",36,32));
        bar.add(statBox);
        bar.add(Ui.button("统 计",e->doStat()));
        return bar;
    }
    //把菜品列表填进表格
    private void reload(List<Dish> list){
        String[] cols={"编号","菜名","类别","价格","口味","窗口","销量"};
        Object[][] data=new Object[list.size()][cols.length];
        for(int i=0;i<list.size();i++){
            Dish p=list.get(i);
            data[i][0]=p.getId();
            data[i][1]=p.getName();
            data[i][2]=p.getCategory();
            data[i][3]=p.getPrice();
            data[i][4]=p.getTaste();
            data[i][5]=p.getStall();
            data[i][6]=p.getSales()==null?"":p.getSales();
        }
        Ui.model(table,cols,data);
    }
    //按菜名模糊查询
    private void doSearch(){
        String kw=search.getstr().trim();
        if(kw.isEmpty())
         {
           reload(dao.findAll());
           return;
        }
        reload(dao.findByName(kw));
    }
    //按价格或销量升降序排
    private void doSort(){
        String field=sortBox.getSelectedIndex()==0?"price":"sales";
        boolean asc=orderBox.getSelectedIndex()==0;
        reload(dao.sortBy(field,asc));
    }
    //按类别或口味分组统计并弹窗显示
    private void doStat(){
        String field=statBox.getSelectedIndex()==0?"category":"taste";
        String r=dao.countBy(field);
        if(r==null||r.isEmpty()) Msgbox.info(this,"暂无数据");
        else Msgbox.info(this,statBox.getselect()+"统计：\n"+r);
    }
    //删除选中菜品
    private void doDelete(){
        int id=Ui.id(table);
        if(id<0)
         {
           Msgbox.warn(this,"请先选中一行");
           return;
        }
        if(!Msgbox.confirm(this,"确定删除编号 "+id+" 的菜品吗？")) return;
        if(dao.delete(id))
         {
           Msgbox.info(this,"删除成功");
           reload(dao.findAll());
        }
        else Msgbox.error(this,"删除失败");
    }
    //弹表单新增或修改菜品，src为空就是新增
    private void openForm(Dish src){
        boolean edit=src!=null;
        Formdialog d=new Formdialog(host,edit?"修改菜品":"新增菜品",470,440);
        Dishfields f=new Dishfields();
        f.attach(d,280);
        if(edit) f.fill(src);
        d.setValidator(f::validate);
        d.setOnConfirm(()->{
            Dish p=f.read();
            if(edit) p.setId(src.getId());
            boolean ok=edit?dao.update(p):dao.add(p);
            if(ok) {
               Msgbox.info(this,edit?"修改成功":"新增成功");
               reload(dao.findAll());
            }
            else Msgbox.error(this,edit?"修改失败":"新增失败");
        });
        d.showForm();
    }
    //打开选中菜品的修改表单
    private void doEdit(){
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
        openForm(p);
    }
}
