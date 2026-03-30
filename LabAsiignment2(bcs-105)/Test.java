public class Test {
    public static void main(String[] args) {

        Appliance a = new Appliance("Haier", 500);
        System.out.println("---- Appliance ----");
        a.turnOn();
        a.display();
        System.out.println(a.toString());
        a.turnOff();

        System.out.println();

        WashingMachine wm = new WashingMachine("LG", 800, 7, "Quick, Normal, Heavy");
        System.out.println("---- Washing Machine ----");
        wm.turnOn();
        wm.display();
        System.out.println(wm.toString());
        wm.turnOff();

        System.out.println();

        SmartWashingMachine swm = new SmartWashingMachine(
                "Samsung", 1000, 9, "Auto, Eco, Steam", true, true);

        System.out.println("---- Smart Washing Machine ----");
        swm.turnOn();
        swm.display();
        System.out.println(swm.toString());
        swm.turnOff();
    }
}