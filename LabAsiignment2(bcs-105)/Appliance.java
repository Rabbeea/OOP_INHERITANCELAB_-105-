class Appliance {
    private String brand;
    private int powerRating;

    // Constructor
    public Appliance(String brand, int powerRating) {
        this.brand = brand;
        this.powerRating = powerRating;
    }

    // Methods
    public void turnOn() {
        System.out.println("Appliance is turned ON");
    }

    public void turnOff() {
        System.out.println("Appliance is turned OFF");
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Power Rating: " + powerRating + "W");
    }

    @Override
    public String toString() {
        return "Appliance [Brand=" + brand + ", PowerRating=" + powerRating + "W]";
    }
}