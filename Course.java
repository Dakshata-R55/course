package Course;

public abstract class Course {
    private int couId;
    private int fee;
    private StuInt stu;

    public int getCouId() {
        return couId;
    }

    public void setCouId(int couId) {
        this.couId = couId;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }

    public StuInt getStu() {
        return stu;
    }

    public void setStu(StuInt stu) {
        this.stu = stu;
    }

    public void enroll(){
        this.fee=stu.getDuration()*this.fee;
    }
    public void enrollment(){
        System.out.println("Enrolled for" + stu.getDuration() +"months");
    }
}
