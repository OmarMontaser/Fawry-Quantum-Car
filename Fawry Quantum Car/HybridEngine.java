
public class HybridEngine implements Engine {

    private static final int ELECTRIC_THRESHOLD = 50;

    private final GasEngine gasEngine = new GasEngine();
    private final ElectricEngine electricEngine = new ElectricEngine();
    private Engine activeEngine;

    private boolean running = false;

    @Override
    public void start() {
        running = true;

        activeEngine = electricEngine;
        electricEngine.start();
        System.out.println("  [HybridEngine] started — using ElectricEngine (speed < "
                + ELECTRIC_THRESHOLD + ")");
    }

    @Override
    public void stop() {
        running = false;
        activeEngine.stop();

        if (activeEngine == electricEngine) {
            gasEngine.stop();
        } else {
            electricEngine.stop();
        }
        System.out.println("  [HybridEngine] stopped");
    }

    @Override
    public void increase() {
        if (running) {
            activeEngine.increase();
        }
    }

    @Override
    public void decrease() {
        if (running) {
            activeEngine.decrease();
        }
    }

    @Override
    public void onSpeedChanged(int carSpeed) {
        if (!running) return;

        Engine targetEngine = (carSpeed < ELECTRIC_THRESHOLD)
                ? electricEngine
                : gasEngine;

        if (targetEngine != activeEngine) {

            System.out.println("  [HybridEngine] switching from "
                    + activeEngine.getName() + " to " + targetEngine.getName()
                    + " at " + carSpeed + " km/h");
            activeEngine.stop();
            activeEngine = targetEngine;
            activeEngine.start();
        }

        activeEngine.onSpeedChanged(carSpeed);
    }

    @Override
    public int getSpeed() {
        return running ? activeEngine.getSpeed() : 0;
    }

    @Override
    public String getName() {
        return "HybridEngine";
    }

    public String getActiveEngineName() {
        return activeEngine != null ? activeEngine.getName() : "none";
    }
}
