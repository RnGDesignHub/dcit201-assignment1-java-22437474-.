// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Trotro("GR-1234-24", 15, 5, "Legon-Madina"), new Taxi("GR-2222-24", 20, true), new IntercityBus("AS-3456-24", 45, 30, "STC"), new VipBus("BA-4567-24", 30, 60, "VIP Jeoun", true) };
        for (Vehicle vehicle : vehicles) System.out.printf("%s | 20 km fare: GHS %.2f%n", vehicle.getDetails(), vehicle.calculateFare(20));
        VipBus vip = (VipBus) vehicles[3];
        System.out.println("VIP bus company: " + vip.getCompany());
    }
}
