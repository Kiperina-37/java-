import java.time.LocalTime;
import java.util.Random;

//按当前时段给问候语和暖心文案
public final class Warmtext
{
    private Warmtext()
    {
    }

    private static final Random RANDOM=new Random();

    //六个时段各备六句暖心文案
    private static final String[] LATE_NIGHT={
        "夜深了，忙完记得早点休息，明天还有热乎的早餐等你。",
        "凌晨还在坚持的你辛苦了，喝口水，放松一下眼睛吧。",
        "熬夜也要照顾好自己，愿你今晚好梦，明天元气满满。",
        "世界安静下来了，允许自己停下来歇一歇。",
        "夜再长也会天亮，先把今天的疲惫放下吧。",
        "星星在替你值班，你可以安心去睡了。"
    };

    private static final String[] MORNING={
        "新的一天开始了，记得吃早餐，愿今天顺心又元气满满。",
        "早安！不管今天课多不多，都要先好好照顾自己的胃。",
        "清晨的阳光和热乎的早餐，都很配今天努力的你。",
        "慢慢来，今天只要比昨天前进一点点就很好。",
        "睁开眼睛就是新的开始，愿你今天遇到的小事都温柔。",
        "先吃饱再出发，今天的你一定会闪闪发光。"
    };

    private static final String[] FORENOON={
        "上午辛苦啦，喝口水，伸个懒腰再继续。",
        "不用一口气走很远，专注眼前这一小步就好。",
        "累了就停一停，休息不是偷懒，是在给大脑充电。",
        "你认真做事的样子本身就很棒，不必急着证明什么。",
        "把大任务拆成小目标，一个一个来，你会做得很稳。",
        "愿上午的时间对你温柔一点，难题都绕着你走。"
    };

    private static final String[] NOON={
        "到饭点了，先放下手头的事，挑一份喜欢的午餐吧。",
        "忙碌了一上午，记得按时吃饭，好好犒劳一下自己。",
        "干饭时间到！吃饱了才有力气继续闪闪发光。",
        "中午歇一会儿吧，哪怕闭眼十分钟，下午也会轻松很多。",
        "午餐不只是一顿饭，也是给自己一点小小的奖励。",
        "别凑合，好好吃一顿热的，胃暖了心也会暖。"
    };

    private static final String[] AFTERNOON={
        "下午容易犯困，喝口水歇一歇，别让自己太紧绷。",
        "忙里偷闲也要记得吃点东西，理想的美味正在等你。",
        "下午好，愿接下来的时间顺利又轻松，别忘了犒劳自己。",
        "进度慢一点没关系，稳住节奏就是最好的前进。",
        "困了就眨眨眼、动动肩，你不需要一直满电运行。",
        "给自己一点耐心，所有认真都会慢慢有回音。"
    };

    private static final String[] EVENING={
        "结束了一天的忙碌，辛苦了，挑一份喜欢的晚餐吧。",
        "晚上好，慢慢吃，别急，今天也辛苦你啦。",
        "夜晚适合放松，也适合用一顿热饭治愈自己。",
        "今天没完成的事，交给明天；今晚先把心情放软。",
        "无论今天过得怎样，你都已经很努力地走完了这一天。",
        "愿你今晚吃得暖、睡得香，明天醒来又是崭新的一页。"
    };

    //按小时返回对应的问候语
    public static String greeting(LocalTime t)
    {
       int h=t.getHour();
       if(h<6) return "凌晨好";
       if(h<9) return "早上好";
       if(h<12) return "上午好";
       if(h<14) return "中午好";
       if(h<18) return "下午好";
       return "晚上好";
    }

    //按小时从对应时段里随机取一句暖心话
    public static String text(LocalTime t)
    {
       int h=t.getHour();
       if(h<6) return pick(LATE_NIGHT);
       if(h<9) return pick(MORNING);
       if(h<12) return pick(FORENOON);
       if(h<14) return pick(NOON);
       if(h<18) return pick(AFTERNOON);
       return pick(EVENING);
    }

    //从数组里随机抽一句
    private static String pick(String[] arr)
    {
       return arr[RANDOM.nextInt(arr.length)];
    }
}
