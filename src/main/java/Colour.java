import java.awt.*;
import java.util.*;
//对颜色进行枚举封装，通过传入lable枚举出颜色枚举
public class Colour
  {
    public enum Colourset {
          WHITE(0, 255,255,255, "白"),
          BLACK(1, 0, 0,0, "黑"), 
        TRANSPARENT_BG(2, 250,248,252,  "窗口背景"), 
        CARD_BG(3,  255, 255, 255, "卡片背景"),  
           HOVER_BG(4, 240,  240,  245,  "悬停背景"),
        DISABLED_BG(5, 210, 210,  215, "禁用背景"), 
          TEXT_PRIMARY(10,  60,  60, 70, "主文字"),  
        TEXT_SECONDARY(11,120,  120, 130,  "次文字"), 
         TEXT_PLACEHOLDER(12,160, 160, 170, "占位文字"), 
        TEXT_DISABLED(13,180,180,  190, "禁用文字"),
        BORDER(20,  200, 200, 210,"默认边框"),
       BORDER_LIGHT(21, 225, 225,232,  "浅边框"),  
        BORDER_FOCUS(22, 233,  84,128,  "聚焦边框"), 
        ACCENT(30,  233,  84,128, "主强调色"),
         ACCENT_DARK(31, 200,  60, 100, "强调色深"),
         ACCENT_LIGHT(32, 250,180, 205,  "强调色浅"), 
        SUCCESS(40, 46,160,  67, "成功"),  
        WARNING(41,245, 158, 11, "警告"), 
        ERROR(42,220,53,69,  "错误"),
       INFO(43, 59, 130, 246,"信息");
        private int r,  b,  g;
          private String lable;
           Colourset(int code, int r, int g,int b, String lable){
            this.r= r;
              this.g =g;
              this.b= b;
              this.lable= lable;
        }
        //通过传入的字符进for一一比较出要用的Colourset关键字，找不到就返回白色
        static Colourset set(String str){
            for(Colourset s:values()){
                if(s.lable.equals(str)){
                    return s;
                 }
            }
              return WHITE;
          }
        //根据实例化Colourset对象的RGB返回java的颜色对象
        public Color tocolor(){
           return new Color(r, g, b);
        }

    }

}
