import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//对java对话框封装，便于重用
public class Formdialog extends JDialog {
    //接口，为了子类提交对话框检查
    public interface Validator{
        String check();
    }
    //接口，检查通过后、窗口关闭前的确认回调逻辑。
    public interface Confirmer{
        void run();
    }
    private final Panel body=new Panel();
    private final Button okBtn,cancelBtn;
    private int rowIndex=0;
    private boolean confirmed=false;
    private Validator validator;
    private Confirmer confirmer;
    //根据父窗口，标题，长，高确定对话框，阻塞模式，布局方式，颜色系
    public Formdialog(Window owner,String title,int w,int h){
        super(owner,title,ModalityType.APPLICATION_MODAL);
        setSize(w,h);
        setLocationRelativeTo(owner);
         setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
         Label bar=Ui.label("  "+title,"白","主强调色","左",1,16,0,0);
        bar.setBorder(BorderFactory.createEmptyBorder(10,14,10,14));
        add(bar,BorderLayout.NORTH);
         body.setLayout(new Mylayout(4));
         body.setBackground(Colour.Colourset.CARD_BG.tocolor());
         add(body,BorderLayout.CENTER);
         JPanel foot=new JPanel(new FlowLayout(FlowLayout.RIGHT,10,8));
        foot.setBackground(Colour.Colourset.CARD_BG.tocolor());
        Button ok=Ui.primary("确 定",null,90,34,14);
        Button cancel=Ui.plain("取 消",null,90,34);
        okBtn=ok;cancelBtn=cancel;
        foot.add(cancel);foot.add(ok);
        add(foot,BorderLayout.SOUTH);
        cancel.addActionListener(e->dispose());
        ok.addActionListener(e->{
            if(validator!=null){
                String err=validator.check();
                if(err!=null)
                 {
                   Msgbox.warn(this,err);
                   return;
                }
            }
            confirmed=true;
            if(confirmer!=null) confirmer.run();
            dispose();
        });
    }
    //自定义组件泛型，传给宽，
    public <T extends JComponent> T field(String label,int w,T c)
    {
       Ui.size(c,w,34);
       return addField(label,c);
     }
     //创建一个文本框行
    public Textfield text(String label,int w)
     {
       return field(label,w,new Textfield(20,""));
    }
    //创建一个密码框行
    public Passwordfield pass(String label,int w)
    {
       return field(label,w,new Passwordfield(20,""));
     }
     //创建一个下拉框行
    public Combobox combo(String label,int w,String... items)
    {
       return field(label,w,new Combobox(items));
     }
     //标签+输入组件成对加入body
    public <T extends JComponent> T addField(String labelText,T field){
        Label lb=Ui.label(labelText,"主文字","窗口背景","左",0,14,96,34);
        String key="row"+rowIndex++;
        lb.putClientProperty("row",key);
        field.putClientProperty("row",key);
        Dimension d=field.getPreferredSize();
        field.setPreferredSize(new Dimension(d.width,34));
        body.add(lb);
        body.add(field);
        return field;
    }
    //设置
    public void setValidator(Validator v)
     {
       this.validator=v;
    }
    public void setOnConfirm(Confirmer c) {
        this.confirmer=c;
    }
    public void setReadOnly(){
        okBtn.setText("关 闭");
        cancelBtn.setVisible(false);
        for(Component c:body.getComponents()){
            if(c instanceof javax.swing.text.JTextComponent) ((javax.swing.text.JTextComponent)c).setEditable(false);
            if(c instanceof JComboBox) ((JComboBox)c).setEnabled(false);
        }
    }
    public boolean showForm() {
        setVisible(true);
        return confirmed;
    }
}
