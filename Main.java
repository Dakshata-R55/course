package Course;
import java.math.BigInteger;
import java.util.Scanner;
public class Main {
public static void main(String args[]){
StuInt st=new Student(5,"online");
StuInt st1=new Student();

Scanner sca=new Scanner(System.in);
System.out.println("Enter the course type :");
String intCourseTyp = sca.nextLine();
System.out.println("Enter the duration");
BigInteger intDur=new BigInteger(sca.nextLine());

st1.setCouTyp(intCourseTyp);
st1.setDuration(intDur.intValue());

if(st.getCouTyp().equals("online"));
    {
        CouIrsent ol = new OnlineCourse(76, 2000);
        ol.setStu(st);
        st.setOl(ol);
        ol.enroll();
        ol.enrollment();
        System.out.println(st.getOl().getCouId());
        System.out.println(st.getOl().getFee());
    }
else if(st.getCouTyp().equals("ofline"))
{
        CouIrsent of = new OflineCourse(25, 5000);
        of.setStu(st);
        st.setOl(of);
        of.enroll();
        of.enrollment();
        System.out.println(st.getOl().getCouId());
        System.out.println(st.getOl().getFee());

    }

    if(st1.getCouTyp().equals("online"));
    {
        CouIrsent ol = new OnlineCourse();
        ol.setCouId(35);
        ol.setFee(5000);
        ol.setStu(st1);
        st1.setOl(ol);
        ol.enroll();
        ol.enrollment();
        System.out.println(st1.getOl().getCouId());
        System.out.println(st1.getOl().getFee());
    }
else if(st1.getCouTyp().equals("ofline"))
    {
        CouIrsent of = new OflineCourse();
        of.setCouId(35);
        of.setFee(5000);
        of.setStu(st1);
        st1.setOl(of);
        of.enroll();
        of.enrollment();
        System.out.println(st1.getOl().getCouId());
        System.out.println(st1.getOl().getFee());

    }


}
}
