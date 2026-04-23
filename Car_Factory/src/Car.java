// Car.java
public class Car {
    private Engine engine;
    private int speed;
    private boolean running;

    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
        this.running = false;
    }

    public void start() {
        this.running = true;
        this.speed = 0;
        this.engine.setSpeed(0);
        System.out.println("Car STARTED with " + this.engine.getType());
    }

    public void stop() {
        if (!this.running) {
            System.out.println("Car is already stopped!");
            return;
        }
        while (this.speed > 0) {
            brake();
        }
        this.engine.setSpeed(0);
        this.running = false;
        System.out.println("Car STOPPED.");
    }

    public void accelerate() {
        if (!this.running) {
            System.out.println("Car is not started!");
            return;
        }
        if (this.speed + 20 > 200) {
            System.out.println("Cannot exceed 200 km/h!");
            return;
        }
        this.speed += 20;
        for (int i = 0; i < 20; i++) {
            this.engine.increase();
        }
        System.out.println("Car speed: " + this.speed + " km/h | " 
            + this.engine.getType() + " speed: " + this.engine.getSpeed());
    }

    public void brake() {
        if (!this.running) {
            System.out.println("Car is not started!");
            return;
        }
        this.speed -= 20;
        if (this.speed < 0) {
            this.speed = 0;
        }
        for (int i = 0; i < 20; i++) {
            this.engine.decrease();
        }
        System.out.println("Car speed: " + this.speed + " km/h | " 
            + this.engine.getType() + " speed: " + this.engine.getSpeed());
    }

    public Engine getEngine() {
        return this.engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        this.engine.setSpeed(this.speed);
        System.out.println("Engine replaced with " + this.engine.getType());
    }

    public int getSpeed() {
        return this.speed;
    }

    public boolean isRunning() {
        return this.running;
    }
}