// Name: Essar Jehu | ID: 22479983 | Q2: Inheritance
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-4004-22", 18, 3.0, "Tema - Accra"),
            new Taxi("GW-6910-24", 5.0, true),
            new IntercityBus("AS-8821-26", 49, 50.0, "STC"),
            new VipBus("GT-9001-25", 40, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails() + " | 20km Fare: GHS " + v.calculateFare(20.0));
        }
    }
}