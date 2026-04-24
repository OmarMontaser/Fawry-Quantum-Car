public class ElectricEngine implements Engine {

    private int speed = 0;
    private boolean running = false;

    @Override
    public void start() {
        running = true;
        speed = 0;
        System.out.println("  [ElectricEngine] started (speed=0)");
    }

    @Override
    public void stop() {
        running = false;
        speed = 0;
        System.out.println("  [ElectricEngine] stopped");
    }

    @Override
    public void increase() {
        if (running) {
            speed++;
        }
    }

    @Override
    public void decrease() {
        if (running && speed > 0) {
            speed--;
        }
    }

    @Override
    public void onSpeedChanged(int carSpeed) {
        if (running) {
            speed = carSpeed;
            System.out.println("  [ElectricEngine] synced to car speed: " + speed + " km/h");
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public String getName() {
        return "ElectricEngine";
    }
}