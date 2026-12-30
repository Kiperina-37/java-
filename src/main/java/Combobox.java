import java.awt.*;
 import javax.swing.*;
//对java下拉列表进行封装，便于重用
 public class Combobox extends JComboBox{
    private int num;
    private int nowindex;
    Combobox()
     {
     }
    Combobox(Object[] items){
        super(items);
        num=items.length;
    }
    //统计选项个数
    public int count(){
        num = this.getItemCount();
          return num;
      }
      //加入选项
       public void add(Object item){
         this.addItem(item);
         num=this.getItemCount();
     }
     //根据引索得到对应选项的名字
     public String get(int index){
         if(index>this.getItemCount()-1||index<0)
         {
            return null;
         }

        Object o = this.getItemAt(index);
        return o==null?null:o.toString();
    }
    //得到现在选项的引索
       public int getindex(){
       nowindex= this.getSelectedIndex();
        return nowindex;
    }
    //设置现在选项的引索
       public void setindex(int i){
       nowindex=i;
       this.setSelectedIndex(nowindex);
    }
    //得到现在选项的名字
     public String getselect(){
       Object sel = this.getSelectedItem();
        if(sel==null){
            return null;
           } else {
               return sel.toString();
       }

    }
    //设置选项的名字
     public void set(Object item)
       {
       this.setSelectedItem(item);
    }
    //根据引索移除选项
    public void removeAt(int index){
        this.removeItemAt(index);
        num=this.getItemCount();
        nowindex = getindex();
    }
    //移除指定选项
    public void remove(Object item){
        this.removeItem(item);
        num=this.getItemCount();
    }
  }
