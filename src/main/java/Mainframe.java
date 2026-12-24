import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//登录后的主窗口，按角色搭菜单和卡片页面
public class Mainframe extends Frame {
    final int userId;
    final String role;
    final String username;
    private final CardLayout cards=new CardLayout();
    private final Panel content=new Panel();
    private final Panel nav=new Panel();
    private Button currentNav;
    private final java.util.List<Button> menuBtns=new java.util.ArrayList<>();
    //菜单点击：按card属性切页面，或处理改密、退出、技术支持
    private final ActionListener navClick=e->{
        Object src=e.getSource();
        if(!(src instanceof Button btn)) return;
        Object prop=btn.getClientProperty("card");
        if(prop==null) return;
        String card=prop.toString();
        if("exit".equals(card)) {
            doExit();
            return;
        }
        if("pwd".equals(card))
         {
            changePassword();
            return;
        }
        if("support".equals(card))
         {
           new Techsupport(this).setVisible(true);
           return;
        }
        highlight(btn);
        cards.show(content,card);
    };
    //用户编号，角色，用户名
    Mainframe(int userId,String role,String username){
        super("校园食堂外卖点餐推荐系统",1100,720,false,3);
        this.userId=userId;
        this.role=role;
        this.username=username;
        build();
        setVisible(true);
    }
    //搭顶栏、菜单和内容区，默认显示第一张卡片
    private void build(){
        Panel root=new Panel(new Mylayout(2));
        setContentPane(root);
        root.add(buildTop());
        root.add(buildNav());
        root.add(buildContent());
        if(!menuBtns.isEmpty()){
            Button first=menuBtns.get(0);
            highlight(first);
            cards.show(content,first.getClientProperty("card").toString());
        }
        validate();
    }
    //顶栏放系统名和当前用户
    private Panel buildTop(){
        Panel top=new Panel(new BorderLayout());
        Ui.area(top,"top");
        top.setPreferredSize(new Dimension(0,56));
        top.setBackground(Colour.Colourset.CARD_BG.tocolor());
        String who="admin".equals(role)?"管理员":"会员";
        top.add(Ui.brand("  校园食堂外卖点餐推荐系统"),BorderLayout.WEST);
        top.add(Ui.user("当前用户："+username+"（"+who+"）   "),BorderLayout.EAST);
        return top;
    }
    //按角色生成功能菜单，底部放通用工具按钮
    private Panel buildNav(){
        Ui.area(nav,"nav");
        nav.setPreferredSize(new Dimension(196,0));
        nav.setBackground(Colour.Colourset.CARD_BG.tocolor());
        nav.setLayout(new BoxLayout(nav,BoxLayout.Y_AXIS));
        nav.setBorder(BorderFactory.createMatteBorder(0,0,0,1,Colour.Colourset.BORDER_LIGHT.tocolor()));
        Label group=Ui.label("  功能菜单","次文字","卡片背景","左",0,13,196,34);
        group.setAlignmentX(Component.LEFT_ALIGNMENT);
        nav.add(group);
        nav.add(Box.createVerticalStrut(6));
        if("admin".equals(role)) addMenu("菜品管理","admin");
        else{
            addMenu("我的饮食档案","info");
            addMenu("找外卖","find");
            addMenu("菜品推荐","match");
        }
        nav.add(Box.createVerticalGlue());
        nav.add(Box.createVerticalStrut(8));
        nav.add(new javax.swing.JSeparator());
        nav.add(Box.createVerticalStrut(8));
        addUtil("修改密码","pwd");
        addUtil("退出系统","exit");
        addUtil("技术支持","support");
        return nav;
    }
    //加一个功能菜单按钮并挂card属性
    private void addMenu(String text,String card){
        Button b=Ui.card(Ui.menu("  "+text,180,44,15),card);
        b.addActionListener(navClick);
        nav.add(b);
        nav.add(Box.createVerticalStrut(4));
        menuBtns.add(b);
    }
    //加一个底部工具按钮并挂card属性
    private void addUtil(String text,String card){
        Button b=Ui.card(Ui.menu("  "+text,180,40,14),card);
        b.addActionListener(navClick);
        nav.add(b);
        nav.add(Box.createVerticalStrut(4));
    }
    //把当前菜单按钮高亮，其余恢复普通颜色
    private void highlight(Button btn){
        if(currentNav!=null){
            currentNav.setBackground(Colour.Colourset.CARD_BG.tocolor());
            currentNav.setForeground(Colour.Colourset.TEXT_SECONDARY.tocolor());
        }
        currentNav=btn;
        btn.setBackground(Colour.Colourset.ACCENT.tocolor());
        btn.setForeground(Colour.Colourset.WHITE.tocolor());
    }
    //切换指定卡片并同步高亮菜单
    public void showCard(String card){
        for(Button b:menuBtns){
            if(card.equals(b.getClientProperty("card"))){
                highlight(b);
                break;
            }
        }
        cards.show(content,card);
    }
    //按角色把各个功能页面加到卡片容器
    private Panel buildContent(){
        Ui.area(content,"content");
        content.setLayout(cards);
        content.setBackground(Colour.Colourset.TRANSPARENT_BG.tocolor());
        if("admin".equals(role)) content.add(new Adminpanel(this),"admin");
        else{
            content.add(new Memberinfopanel(this),"info");
            content.add(new Findpanel(this),"find");
            content.add(new Recommendpanel(this),"match");
        }
        return content;
    }
    //弹表单校验原密码后修改密码
    private void changePassword(){
        Formdialog d=new Formdialog(this,"修改密码",430,300);
        Passwordfield old=d.pass("原密码",270);
        Passwordfield p1=d.pass("新密码",270);
        Passwordfield p2=d.pass("确认密码",270);
        d.setValidator(()->new Userservice().check(username,old.getstr(),p1.getstr(),p2.getstr()));
        d.setOnConfirm(()->{
            String err=new Userservice().change(userId,username,old.getstr(),p1.getstr(),p2.getstr());
            if(err==null) Msgbox.info(this,"密码修改成功");
            else Msgbox.error(this,err);
        });
        d.showForm();
    }
    //确认后关闭主窗口
    private void doExit(){
        if(Msgbox.confirm(this,"确定要退出系统吗？")) dispose();
    }
}
