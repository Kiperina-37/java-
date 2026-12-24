//用户点餐偏好的类，一个用户一条
public class Preference
{
    private int id;
    private int userId;
    private String wantCategory;
    private Integer wantMinPrice;
    private Integer wantMaxPrice;
    private String wantTaste;
    private String wantStall;

    //编号，用户编号，希望类别，最低价格，最高价格，希望口味，希望窗口
    public Preference()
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

    public int getUserId()
    {
       return userId;
    }

    public void setUserId(int userId)
    {
       this.userId=userId;
    }

    public String getWantCategory()
    {
       return wantCategory;
    }

    public void setWantCategory(String wantCategory)
    {
       this.wantCategory=wantCategory;
    }

    public Integer getWantMinPrice()
    {
       return wantMinPrice;
    }

    public void setWantMinPrice(Integer wantMinPrice)
    {
       this.wantMinPrice=wantMinPrice;
    }

    public Integer getWantMaxPrice()
    {
       return wantMaxPrice;
    }

    public void setWantMaxPrice(Integer wantMaxPrice)
    {
       this.wantMaxPrice=wantMaxPrice;
    }

    public String getWantTaste()
    {
       return wantTaste;
    }

    public void setWantTaste(String wantTaste)
    {
       this.wantTaste=wantTaste;
    }

    public String getWantStall()
    {
       return wantStall;
    }

    public void setWantStall(String wantStall)
    {
       this.wantStall=wantStall;
    }
}
