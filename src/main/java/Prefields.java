import java.awt.*;
import javax.swing.*;

//点餐偏好表单字段，会员档案页用
public class Prefields
{
    private static final String[] LABELS={"希望类别","最低价格","最高价格","希望口味","希望窗口"};
    public final Textfield wmin=new Textfield(6,""),wmax=new Textfield(6,""),wstall=new Textfield(16,"");
    public final Combobox wcat=new Combobox(new Object[]{"荤菜","素菜","主食","饮品","甜点","不限"}),
        wtaste=new Combobox(new Object[]{"不限","辣","微辣","不辣","甜","清淡"});

    public JComponent[] all()
    {
       return new JComponent[]{wcat,wmin,wmax,wtaste,wstall};
    }

    //把5个偏好字段按标签和宽度加到面板里
    public void attach(Panel p,int w)
    {
       JComponent[] a=all();
       for(int i=0;i<a.length;i++) p.add(Ui.row(LABELS[i],w,a[i]));
    }

    //把偏好对象填进表单
    public void fill(Preference p)
    {
       wcat.set(p.getWantCategory());
       wmin.setstr(p.getWantMinPrice()==null?"":String.valueOf(p.getWantMinPrice()));
       wmax.setstr(p.getWantMaxPrice()==null?"":String.valueOf(p.getWantMaxPrice()));
       wtaste.set(p.getWantTaste());
       wstall.setstr(Ui.nz(p.getWantStall()));
    }

    //检查最低最高价格是不是整数
    public String validate()
    {
       if(!wmin.getstr().trim().isEmpty()&&!Ui.isInt(wmin.getstr())) return "最低价格必须是整数";
       if(!wmax.getstr().trim().isEmpty()&&!Ui.isInt(wmax.getstr())) return "最高价格必须是整数";
       return null;
    }

    //把表单内容写进偏好对象
    public void read(Preference p)
    {
       p.setWantCategory(wcat.getselect());
       p.setWantMinPrice(Ui.integer(wmin.getstr()));
       p.setWantMaxPrice(Ui.integer(wmax.getstr()));
       p.setWantTaste(wtaste.getselect());
       p.setWantStall(wstall.getstr().trim());
    }
}
