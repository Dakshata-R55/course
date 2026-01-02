package Course;

public class Student implements StuInt {
    private  int duration;
    private String couTyp;
    private CouIrsent ol;
    private CouIrsent of;

  public Student(int dur,String couTyp){
        this.setDuration(dur);
        this.setCouTyp(couTyp);
    }
public Student(){}


    public String getCouTyp() {
        return couTyp;
    }

    public void setCouTyp(String couTyp) {
        this.couTyp = couTyp;
    }

    public CouIrsent getOl() {
        return ol;
    }

    public void setOl(CouIrsent ol) {
        this.ol = ol;
    }

    public CouIrsent getOf() {
        return of;
    }

    public void setOf(CouIrsent of) {
        this.of = of;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
