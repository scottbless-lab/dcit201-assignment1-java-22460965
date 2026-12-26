//SCOTT BLESSING YAWSON
//22460965
//QUESTION 2 SOLUTION
public class IntercityBus extends Vehicle{
    private String company ;

    public IntercityBus(String registrationNumber,int capacity,double baseFare,String company){
        super(registrationNumber,capacity,baseFare);
        this.company = company;
    }

    public String getCompany(){
        return company;
    }

    @Override
    public String getDetail(){
        return super.getDetail() + "Company: " + company;
    }

}