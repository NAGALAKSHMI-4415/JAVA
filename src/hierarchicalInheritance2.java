class bank1
{
    String ifsc;
    bank1(String ifsc)
    {
        this.ifsc=ifsc;
    }

    {
        System.out.println(ifsc);
    }
}
class person1 extends bank1
{
    String name;
    String address;
    person1(String ifsc,String name,String address)
    {
        super(ifsc);
        this.name=name;
        this.address=address;
    }

    public void p1details ()
    {
        System.out.println(name+" "+address+" "+ifsc);
    }
}
class person2 extends bank1
{
    String name;
    double accno;
    person2(String ifsc,String name,double accno)
    {
        super(ifsc);
        this.name=name;
        this.accno=accno;
    }

    public void p2details ()
    {
        System.out.println(name+" "+accno+" "+ifsc);
    }

}
public class hierarchicalInheritance2{
    public static void main(String[] args){
        person1 obj=new person1("148018","Nagalakshmi","Iragampalli");
        obj.p1details();
        person2 obj1=new person2("148022","Lakshmi",14801015);
        obj1.p2details();

    }
}

