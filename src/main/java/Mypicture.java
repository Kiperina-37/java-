import java.awt.*;
import javax.swing.*;
  import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.*;

//对图片面板封装，按名字取图片画出来，可设透明度
public class Mypicture extends JPanel{
    private String name;
     private double alpha;
    private boolean fit;
    public Mypicture()
     {
    }
    public Mypicture(String name, double alpha){
        this(name, alpha, false);
      }
    //图片名字，透明度，是否完整显示（false是裁切铺满）
    public Mypicture(String name, double alpha, boolean fit){
        this.name= name;
        this.alpha= alpha;
        this.fit= fit;
      }
    @Override
    //按名字读图片，fit为true时等比完整显示，否则裁切铺满
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
           try{
            File file = new File(photo.get(name));
            BufferedImage image = ImageIO.read(file);
            if(image!=null){
                int imgW = image.getWidth(),  imgH = image.getHeight();
                int w =getWidth(), h =getHeight();
                int fitW,fitH;
                if(fit)
                 {
                    double scale=Math.min((double)w/imgW,(double)h/imgH);
                    fitW=(int)(imgW*scale);
                    fitH=(int)(imgH*scale);
                 }
                else
                 {
                    fitW=w;
                    fitH=w*imgH/imgW;
                    if(fitH<h)
                     {
                        fitH=h;
                        fitW=h*imgW/imgH;
                     }
                 }
                int fitX = (w-fitW)/2,fitY =(h-fitH)/2;
                   Graphics2D g2 = (Graphics2D)g.create();
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float)alpha));
                g2.drawImage(image,fitX, fitY, fitW, fitH, this);
                g2.dispose();
            }

          } catch (Exception e) {
            System.out.println("Exception");
        }
    }
     //图片名字和路径的对应表
     public enum photo{
        FIRST("pictures/1.jpg","登录界面"),
        SECOND("pictures/2.jpg", "测试界面"),
        THIRD("pictures/3.jpg", "技术支持界面"),
         FORTH("pictures/4.jpg", "日常1"),
         FIFTH("pictures/5.jpg", "日常2"),
         SIXTH("pictures/6.png", "日常3"),
         SEVENTH("pictures/7.png", "日常4");
        private String position;
        private String name;
        photo(String position, String name){
            this.position= position;
            this.name =name;
        }

        //通过传入的名字找到图片路径，找不到就返回登录背景
        public static String get(String name){
           for(photo s:values())
             {
               if(s.name.equals(name))
                 {
                   return s.position;
               }

           }

           return FIRST.position;
       }
      }
}
