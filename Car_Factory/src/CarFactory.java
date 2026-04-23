// CarFactory.java
public class CarFactory {

    private Engine createEngine(String type) {
        switch (type.toLowerCase()) {
            case "gas":
                return new GasEngine();
            case "electric":
                return new ElectricEngine();
            case "hybrid":
                return new HybridEngine();
            default:
                throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }

    public Car createCar(String engineType) {
        Engine engine = createEngine(engineType);
        Car car = new Car(engine);
        System.out.println("Factory created car with " + engine.getType());
        return car;
    }

    public void replaceEngine(Car car, String engineType) {
        Engine newEngine = createEngine(engineType);
        car.setEngine(newEngine);
    }
}