package Course;

public class OnlineCourse extends Course implements OnlineInt{



public OnlineCourse(int couId,int fee){
    this.setFee(fee);
    this.setCouId(couId);
}

public OnlineCourse(){}

}
