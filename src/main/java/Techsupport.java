  import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//技术支持窗口，背景分层加可滚动的文本
 public class Techsupport extends Frame {
    //技术支持文案
    private static final String TEXT =String.join("\n",
        "Powered by 鸣神大社硬件研发（Grand Narukami Shrine Hardware Research and Development）",
        "Designed by 珊瑚宫软件研发（Sangonomiya Software Research and Development）",
        "Love comes from 樱汐嵌入式（Yingxi Embedded）", 
          "",  
        "",  
          "The rankings of Inazuma Electrical Engineering have just been finalized.",
        "稻妻工学的排名刚刚已经确定。", 
        "Paimon did not make it into the top ten. She is not from the field of electrical engineering. — Paimon Broadcasting Station.", 
        "派蒙没进前十名，不是工科的。——派蒙广播站。",
        "Sangonomiya Kokomi ranks ninth. Her algorithms are incredibly powerful. — Sangonomiya Software Research and Development.",
        "珊瑚宫心海第九名，算法很给力。——珊瑚宫软件研发。", 
         "Yumemizuki Mizuki ranks eighth. She is a versatile all-rounder. — Yumemizuki Electrical Automation.",
        "梦见月瑞希第八名，是个万金油。——梦见月电气自动化。", 
        "Yoimiya ranks seventh. She is a hands-on practitioner. — Naganohara Home Appliance Repair.",
          "长野原宵宫第七名，是个实干家。——长野原家电维修。",
        "Kamisato Ayaka ranks sixth. She is cautious and meticulous in every detail. — Kamisato Microelectronics.", 
         "神里绫华第六名，谨小又慎微。——神里微电子。",
        "Yae Miko ranks fifth. She is the queen of small-signal hardware. — Grand Narukami Shrine Hardware Research and Development.",
        "八重神子第五名，小信号女王。——鸣神大社硬件研发。",
          "Kitsune Saiguu ranks fourth. She is a powerhouse in high-voltage engineering. — Grand Narukami Shrine Hardware Research and Development.",
          "狐斋宫第四名，高压的强者。——鸣神大社硬件研发。",
          "Raiden Ei ranks third. She is a master of direct current (DC). — Inazuma Electrical Engineering.", 
        "雷电影第三名，直流的大师。——稻妻电气工程。",
           "Raiden Makoto ranks second. She is an expert in alternating current (AC). — Inazuma Electrical Engineering.", 
         "雷电真第二名，交流的专家。——稻妻电气工程。",
        "And The Arriver ranks first. — Ying Xi Embedded.",  
       "而降临者（荧）排第一。——樱汐嵌入式。",
        "For software design, turn to Sangonomiya Software Research and Development.",
           "软件设计就找珊瑚宫软件研发。", 
        "For hardware design, turn to Grand Narukami Shrine Hardware Research and Development.",
          "硬件设计就找鸣神大社硬件研发。",  
           "If we want to achieve a true leap forward, their collaboration must flow without any obstruction.", 
        "如果要实现真正的飞跃，那就要合作畅通无比。",  
         "Do you remember all of this?", 
        "你记住了吗？",
           "Theme: Electrical Engineering. Rise up.", 
       "主题：带电工科，你崛起吧。",
          "",
          "",
        "《大家一起学EE(Electrical Engineering)》",
          "降临者是一个小小的荧",
          "小小的荧十分有 力量",
          "虽然荧降临在 稻妻国",
          "但荧的专业是 SE(Software Engineering)",
          "荧的对手叫做 深渊党",
          "他们把稻妻推向 内战",
          "但荧的朋友们 会理工",
          "行动要快快滴 落实到",
          "梦见月 长野原 雷电真 珊瑚宫",
          "I'm a conductor",
          "所有内存都可用",
          "写程序 焊板子 所有朋友都帮忙",
          "从南桥到北桥 我就前往稻妻城",
          "啊~啊~啊~啊~啊~啊~啊~啊~",
          "",
          ""
    );
    private final Window owner;
    //传入父窗口，打开时禁用父窗口，关闭时恢复
    public Techsupport(Window owner){
        super("技术支持",  780,720, false, 2);
       this.owner= owner;
         setLocationRelativeTo(owner);
        if(owner!=null) owner.setEnabled(false);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                if(owner!=null) owner.setEnabled(true);
                   dispose();
             }

        });
        JLayeredPane layer = new JLayeredPane();
        setContentPane(layer);
        Mypicture bg= new Mypicture("技术支持界面", 0.5);
       bg.setOpaque(true);
        bg.setBackground(Colour.Colourset.CARD_BG.tocolor());
       layer.add(bg,  JLayeredPane.DEFAULT_LAYER);
        Panel page = new Panel();
        page.setOpaque(false);
        page.setLayout(new BorderLayout(0,  8));
        page.setBorder(BorderFactory.createEmptyBorder(18, 26,18,26));
           JTextArea area =new JTextArea();
        area.setText(TEXT);
        area.setColumns(10);
        area.setEditable(false);
        area.setLineWrap(true);
       area.setWrapStyleWord(true);
        area.setOpaque(false);
        area.setFont(Fonts.of("Microsoft YaHei UI",0, 18));
           area.setForeground(Colour.Colourset.TEXT_PRIMARY.tocolor());
         area.setCaretPosition(0);
         JScrollPane scroll = new JScrollPane(area);
       scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
       scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        page.add(scroll,  BorderLayout.CENTER);
          layer.add(page, JLayeredPane.PALETTE_LAYER);
        addComponentListener(new ComponentAdapter(){
            //窗口大小变化时背景和文本页一起铺满
            public void componentResized(ComponentEvent e){
                int w = getWidth(),  h = getHeight();
                bg.setBounds(0,0,w,h);
                page.setBounds(0,0,w,h);
                page.doLayout();
                 scroll.doLayout();
              }

           });
        bg.setBounds(0, 0,getWidth(),  getHeight());
          page.setBounds(0,  0, getWidth(), getHeight());
        page.doLayout();
        scroll.doLayout();
       }

}
