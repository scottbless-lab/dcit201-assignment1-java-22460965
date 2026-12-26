//SCOTT BLESSING YAWSON
//22460965
//QUESTION 2 SOLUTION
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Vehicle("GR-5434-24", 24, 16), new Trotro("GR-2222-24", 18, 8, "Accra - Madina"), new Taxi("GR-3333-24", 4, true), new IntercityBus("GR-4444-24", 50, 20, "STC"), new VipBus("GR-1355-24", 30, 20, "VIP SCOTT", true)};


        for (Vehicle v : vehicles) {
            System.out.println(v.getDetail());
            System.out.println("The fare for 20 km: GHC " + v.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}