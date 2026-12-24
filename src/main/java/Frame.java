import javax.swing.*;

//对java窗口封装，便于重用
  public class Frame extends JFrame{
    //窗口关闭方式的枚举，用数字对应java的关闭常量
    private enum states{
         DO_NOTHING_ON_CLOSE(0), 
           HIDE_ON_CLOSE(1), 
           DISPOSE_ON_CLOSE(2), 
        EXIT_ON_CLOSE(3);
        private int num;
        states(int num){
            this.num= num;
          }
        public int getnum()
        {
            return num;
           }

        //通过传入的数字得到关闭方式，找不到就返回默认关闭
        static states get(int num){
             for(states s:values()){
                if(s.num==num){
                       return s;
                }
               }
           return DISPOSE_ON_CLOSE;
         }
      }
    Frame() {
    }
    //窗口标题，宽，高，是否可见，关闭方式
    Frame(String text, int sizex, int sizey,  boolean visible,  int num)
     {
        super(text);
        setSize(sizex, sizey);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(states.get(num).getnum());
           setVisible(visible);
    }
}
