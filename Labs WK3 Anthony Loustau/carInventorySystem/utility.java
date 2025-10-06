package carInventorySystem;

public class utility extends Car {
    private boolean fourWheelDrive;

    public utility(String vinNumber, String make, String model, int Vehiclemileage, boolean fourWheelDrive) {
        super(vinNumber,
                make,
                model,
                Vehiclemileage);
        this.fourWheelDrive = fourWheelDrive;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", 4WD: " + (fourWheelDrive ? "Yes" : "No");
    }
}