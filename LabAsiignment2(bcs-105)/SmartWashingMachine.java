public class SmartWashingMachine extends WashingMachine {
    private boolean wifiEnabled;
    private boolean appControl;

    public SmartWashingMachine(String brand, int powerRating, int capacity,
                               String washModes, boolean wifiEnabled, boolean appControl) {
        super(brand, powerRating, capacity, washModes);
        this.wifiEnabled = wifiEnabled;
        this.appControl = appControl;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("WiFi Enabled: " + wifiEnabled);
        System.out.println("App Control: " + appControl);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", SmartWashingMachine [WiFi=" + wifiEnabled + ", AppControl=" + appControl + "]";
    }
}