//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION
public class Intern extends Employee{

    public static final double stipend = 1200;
    public Intern(String name,String staffID){
        super(name,staffID,1200);
    }

    @Override
    public String getRole() {
        return "Internship role";
    }
}
