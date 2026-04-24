public class CarFactory {

    public enum EngineType {
        GAS,
        ELECTRIC,
        HYBRID
    }
    public Car createCar(EngineType type) {
        Engine engine = buildEngine(type);
        System.out.println("[CarFactory] Created new Car with " + engine.getName());
        return new Car(engine);
    }
    public void replaceEngine(Car car, EngineType type) {
        Engine newEngine = buildEngine(type);
        car.setEngine(newEngine);
    }

    private Engine buildEngine(EngineType type) {
        switch (type) {
            case GAS:    return new GasEngine();
            case ELECTRIC:  return new ElectricEngine();
            case HYBRID:      return new HybridEngine();
            default: throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }
}
