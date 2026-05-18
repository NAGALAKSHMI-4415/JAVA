class sstudent
{
    String sname="M MONIKA";
    String sbranch=" CSE";
    String sroolno="22BBTCS187";
    double sphno=709061111;
}
class employee
{
    String ename="Nagu";
    String eroll="Javadeveloper";
    double esalary=90000;
}

public class StudentandEmployee {
    public static void main(String[] args) {
        sstudent obj=new sstudent();
        employee obj1=new employee();
        System.out.println(obj.sname+" "+obj.sbranch+" "+obj.sroolno+" "+obj.sphno);
        System.out.println(obj1.ename+" "+obj1.eroll+" "+obj1.esalary);
    }
}