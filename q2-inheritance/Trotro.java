//SCOTT BLESSING YAWSON
//22460965
//QUESTION 2 SOLUTION
public class Trotro extends Vehicle{
    private String route;

    public Trotro(String registrationNumber,int capacity,double baseFare,String route){
        super(registrationNumber,capacity,baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + 0.80*km;
    }
    @Override
    public String getDetail(){
        return "Reg:" + getRegistrationNumber() + "|" + "Capacity: "+ getCapacity() + "Route: " + route;
    }

}
