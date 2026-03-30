public class WashingMachine extends Appliance {
    private int capacity;
    private String washModes;

    public WashingMachine(String brand, int powerRating, int capacity, String washModes) {
        super(brand, powerRating);
        this.capacity = capacity;
        this.washModes = washModes;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Capacity: " + capacity + "kg");
        System.out.println("Wash Modes: " + washModes);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", WashingMachine [Capacity=" + capacity + "kg, WashModes=" + washModes + "]";
    }
}