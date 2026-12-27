// Name: Osei Derrick Mensah
// Student ID: 22484814
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("AS-2222-25", 50, 40.0, "Metro Express"),
            new VipBus("GT-9999-26", 30, 60.0, "Metro Express", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println(String.format("Fare for 20 km: GHS %.2f", v.calculateFare(20)));
        }
    }
}
