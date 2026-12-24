import java.awt.*;
import javax.swing.*;

//菜品表单字段，新增、修改、查看详情共用
public class Dishfields
{
    private static final String[] LABELS={"菜名","类别","价格","口味","窗口","销量","简介"};
    public final Textfield name=new Textfield(20,""),price=new Textfield(8,""),stall=new Textfield(16,""),
        sales=new Textfield(10,""),intro=new Textfield(30,"");
    public final Combobox category=new Combobox(new Object[]{"荤菜","素菜","主食","饮品","甜点"}),
        taste=new Combobox(new Object[]{"辣","微辣","不辣","甜","清淡"});

    //按标签顺序返回7个输入组件
    public JComponent[] all()
    {
       return new JComponent[]{name,category,price,taste,stall,sales,intro};
    }

    //把7个字段按标签和宽度挂到对话框里
    public void attach(Formdialog d,int w)
    {
       JComponent[] a=all();
       for(int i=0;i<a.length;i++) d.field(LABELS[i],w,a[i]);
    }

    //把菜品对象填进表单
    public void fill(Dish p)
    {
       name.setstr(Ui.nz(p.getName()));
       category.set(p.getCategory());
       price.setstr(String.valueOf(p.getPrice()));
       taste.set(p.getTaste());
       stall.setstr(Ui.nz(p.getStall()));
       sales.setstr(p.getSales()==null?"":String.valueOf(p.getSales()));
       intro.setstr(Ui.nz(p.getIntro()));
    }

    //检查菜名和价格、销量是不是合法，返回错误提示
    public String validate()
    {
       if(name.getstr().trim().isEmpty()) return "菜名不能为空";
       if(!Ui.isInt(price.getstr())) return "价格必须是整数";
       if(!sales.getstr().trim().isEmpty()&&!Ui.isInt(sales.getstr())) return "销量必须是整数";
       return null;
    }

    //把表单内容读成一个菜品对象
    public Dish read()
    {
       Dish p=new Dish();
       p.setName(name.getstr().trim());
       p.setCategory(category.getselect());
       p.setPrice(Integer.parseInt(price.getstr().trim()));
       p.setTaste(taste.getselect());
       p.setStall(stall.getstr().trim());
       p.setSales(Ui.integer(sales.getstr()));
       p.setIntro(intro.getstr().trim());
       return p;
    }
}
