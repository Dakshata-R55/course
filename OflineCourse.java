package Course;

public class OflineCourse extends Course implements OfflineInt{



    public OflineCourse(int couId,int fee){
        this.setFee(fee);
        this.setCouId(couId);
    }

    public OflineCourse(){}


}
