public class Car {

    private static final int SPEED_STEP    = 20;
    private static final int MAX_SPEED     = 200;
    private static final int MIN_SPEED     = 0;

    private Engine engine;
    private int    speed   = 0;
    private boolean started = false;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        if (started) {
            System.out.println("[Car] Already started.");
            return;
        }
        speed = 0;
        started = true;
        engine.start();
        System.out.println("[Car] Started with " + engine.getName() + " | speed=0 km/h");
    }

    public void stop() {
        if (!started) {
            System.out.println("[Car] Already stopped.");
            return;
        }
        if (speed != 0) {
            System.out.println("[Car] Cannot stop: speed must be 0 first (current=" + speed + " km/h)");
            return;
        }
        started = false;
        engine.stop();
        System.out.println("[Car] Stopped.");
    }

    public void accelerate() {
        if (!started) {
            System.out.println("[Car] Cannot accelerate: engine is not started.");
            return;
        }
        if (speed >= MAX_SPEED) {
            System.out.println("[Car] Already at maximum speed (" + MAX_SPEED + " km/h).");
            return;
        }
        speed = Math.min(speed + SPEED_STEP, MAX_SPEED);
        System.out.println("[Car] Accelerating → " + speed + " km/h");
        engine.onSpeedChanged(speed);
    }

    public void brake() {
        if (!started) {
            System.out.println("[Car] Cannot brake: engine is not started.");
            return;
        }
        if (speed <= MIN_SPEED) {
            System.out.println("[Car] Already at minimum speed (0 km/h).");
            return;
        }
        speed = Math.max(speed - SPEED_STEP, MIN_SPEED);
        System.out.println("[Car] Braking → " + speed + " km/h");
        engine.onSpeedChanged(speed);
    }

    public void setEngine(Engine newEngine) {
        if (started) {
            System.out.println("[Car] Stop the car before replacing the engine.");
            return;
        }
        System.out.println("[Car] Engine replaced: " + engine.getName()
                + " → " + newEngine.getName());
        this.engine = newEngine;
    }

    public int    getSpeed()  { return speed;  }
    public Engine getEngine() { return engine; }
    public boolean isStarted(){ return started; }
}