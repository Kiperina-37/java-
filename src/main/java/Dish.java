//菜的类
public class Dish
{
    private int id;
    private String name;
    private String category;
    private int price;
    private String taste;
    private String stall;
    private Integer sales;
    private String intro;
    //id,名字，分类，价格，味道，窗口，销量，介绍
    public Dish()
    {
    }

    public int getId()
    {
       return id;
    }

    public void setId(int id)
    {
       this.id=id;
    }

    public String getName()
    {
       return name;
    }

    public void setName(String name)
    {
       this.name=name;
    }

    public String getCategory()
    {
       return category;
    }

    public void setCategory(String category)
    {
       this.category=category;
    }

    public int getPrice()
    {
       return price;
    }

    public void setPrice(int price)
    {
       this.price=price;
    }

    public String getTaste()
    {
       return taste;
    }

    public void setTaste(String taste)
    {
       this.taste=taste;
    }

    public String getStall()
    {
       return stall;
    }

    public void setStall(String stall)
    {
       this.stall=stall;
    }

    public Integer getSales()
    {
       return sales;
    }

    public void setSales(Integer sales)
    {
       this.sales=sales;
    }

    public String getIntro()
    {
       return intro;
    }

    public void setIntro(String intro)
    {
       this.intro=intro;
    }

    @Override
    public String toString()
    {
       return name+" "+category+" "+price+"元 "+taste+" "+stall+" "+sales;
    }
}
