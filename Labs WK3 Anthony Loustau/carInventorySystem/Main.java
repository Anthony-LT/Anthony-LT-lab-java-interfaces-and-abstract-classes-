package carInventorySystem;

public class Main {
    public static void main(String[] args) {
        sedan s = new sedan("VIN123", "Toyota", "Camry", 50000);
        utility u = new utility("VIN456", "Jeep", "Wrangler", 30000, true);
        truck t = new truck("VIN789", "Ford", "F-150", 70000, 3.5);

        System.out.println(s.getInfo());
        System.out.println(u.getInfo());
        System.out.println(t.getInfo());
    }
}