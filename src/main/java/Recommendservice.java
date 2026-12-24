import java.util.*;

//按会员偏好给菜品打分并拼出推荐理由
public class Recommendservice {
    //返回每行：编号,菜名,类别,价格,口味,窗口,推荐分,推荐理由，按分数降序
    public List<Object[]> rank(Preference me,List<Dish> all)
    {
       List<Object[]> rows=new ArrayList<>();
       for(Dish p:all)
       {
          //类别和窗口各加3分，价格区间和口味各加2分
          int score=0;
          StringBuilder why=new StringBuilder();
          if(me.getWantCategory()!=null&&me.getWantCategory().equals(p.getCategory()))
          {
             score+=3;
             why.append("类别符合；");
          }
          if(me.getWantMinPrice()!=null&&p.getPrice()>=me.getWantMinPrice())
          {
             score+=2;
             why.append("价格合适；");
          }
          if(me.getWantMaxPrice()!=null&&p.getPrice()<=me.getWantMaxPrice())
          {
             score+=2;
             why.append("未超预算；");
          }
          if(me.getWantTaste()!=null&&!"不限".equals(me.getWantTaste())
             &&me.getWantTaste().equals(p.getTaste()))
          {
             score+=2;
             why.append("口味符合；");
          }
          if(me.getWantStall()!=null&&!me.getWantStall().isEmpty()
             &&me.getWantStall().equals(p.getStall()))
          {
             score+=3;
             why.append("同窗口；");
          }
          if(why.length()==0) why.append("暂无明显匹配项");
          rows.add(new Object[]{p.getId(),p.getName(),p.getCategory(),p.getPrice(),
              p.getTaste(),p.getStall(),score,why.toString()});
       }
       rows.sort((a,b)->((Integer)b[6]).compareTo((Integer)a[6]));
       return rows;
    }
}
