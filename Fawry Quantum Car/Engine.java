public interface Engine {

    void increase();
    void decrease();
    void onSpeedChanged(int carSpeed);
    void start();
    void stop();
    int getSpeed();
    String getName();
}
