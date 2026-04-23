// ElectricEngine.java
public class ElectricEngine implements Engine {
    private int speed;

    public ElectricEngine() {
        this.speed = 0;
    }

    @Override
    public void increase() {
        this.speed++;
    }

    @Override
    public void decrease() {
        if (this.speed > 0) {
            this.speed--;
        }
    }

    @Override
    public int getSpeed() {
        return this.speed;
    }

    @Override
    public void setSpeed(int speed) {
        if (speed >= 0) {
            this.speed = speed;
        }
    }

    @Override
    public String getType() {
        return "Electric Engine";
    }
}