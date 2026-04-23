// HybridEngine.java
public class HybridEngine implements Engine {
    private final GasEngine gasEngine;
    private final ElectricEngine electricEngine;
    private int speed;

    public HybridEngine() {
        this.gasEngine = new GasEngine();
        this.electricEngine = new ElectricEngine();
        this.speed = 0;
    }

    private boolean isElectricMode() {
        return this.speed < 50;
    }

    private void syncEngines() {
        if (isElectricMode()) {
            this.electricEngine.setSpeed(this.speed);
            this.gasEngine.setSpeed(0);
        } else {
            this.gasEngine.setSpeed(this.speed);
            this.electricEngine.setSpeed(0);
        }
    }

    private String getActiveEngineName() {
        return isElectricMode() ? "Electric" : "Gas";
    }

    @Override
    public void increase() {
        this.speed++;
        syncEngines();
        System.out.println("  [Hybrid -> " + getActiveEngineName() + "] speed: " + this.speed);
    }

    @Override
    public void decrease() {
        if (this.speed > 0) {
            this.speed--;
        }
        syncEngines();
        System.out.println("  [Hybrid -> " + getActiveEngineName() + "] speed: " + this.speed);
    }

    @Override
    public int getSpeed() {
        return this.speed;
    }

    @Override
    public void setSpeed(int speed) {
        if (speed >= 0) {
            this.speed = speed;
            syncEngines();
        }
    }

    @Override
    public String getType() {
        return "Hybrid Engine";
    }
}