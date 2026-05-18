abstract class  BANK {
    String tid;
    int amount;

    BANK(String tid, int amount) {
        this.tid = tid;
        this.amount = amount;
    }

    abstract void display();
}

class store extends BANK
{


    String sname;
    store(String tid,int amount,String sname)
    {
        super(tid, amount);
        this.sname=sname;
    }
    public void display()
    {
        System.out.println(tid+" "+amount+" "+sname);
    }
}
class refund extends BANK
{


    String reason;
    refund(String tid,int amount,String reason)
    {
        super(tid, amount);
        this.reason=reason;
    }
    public void display()
    {
        System.out.println(tid+" "+amount+" "+reason);
    }
}

public class Abstract3 {
    public static void main(String[] args) {
        store s=new store("ui4578tgf8",8907,"instamart");
        s.display();
        refund r=new refund("uighf4567i",800,"wrong productus");
        r.display();
    }
}