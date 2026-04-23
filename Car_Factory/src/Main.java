// Main.java
public class Main {
    public static void main(String[] args) {

        CarFactory factory = new CarFactory();

        // --- Gas Car ---
        System.out.println("---------------- GAS CAR ------------------");
        Car gasCar = factory.createCar("gas");
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.stop();

        // --- Electric Car ---
        System.out.println("\n----------------- ELECTRIC CAR----------------- ");
        Car electricCar = factory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.stop();

        // --- Hybrid Car ---
        System.out.println("\n----------------HYBRID CAR-------------");
        Car hybridCar = factory.createCar("hybrid");
        hybridCar.start();
        hybridCar.accelerate();   // 20  -> Electric
        hybridCar.accelerate();   // 40  -> Electric
        hybridCar.accelerate();   // 60  -> Gas
        hybridCar.brake();        // 40  -> Electric
        hybridCar.stop();

        // --- Replace Engine ---
        System.out.println("\n------------- REPLACE ENGINE------------");
        Car car = factory.createCar("gas");
        car.start();
        car.accelerate();
        car.accelerate();
        System.out.println("\n-------------- Replacing engine to Hybrid ------------");
        factory.replaceEngine(car, "hybrid");
        car.accelerate();
        car.stop();
    }
}