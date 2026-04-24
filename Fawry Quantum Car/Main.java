
public class Main {

    private static final String DIVIDER =
            "═══════════════════════════════════════════════════════";

    public static void main(String[] args) {

        CarFactory factory = new CarFactory();

        section("1. GAS CAR");

        Car gasCar = factory.createCar(CarFactory.EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.brake();
        gasCar.brake();
        gasCar.stop();

        section("2. ELECTRIC CAR");
        Car electricCar = factory.createCar(CarFactory.EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.brake();
        electricCar.stop();

        section("3. HYBRID CAR — engine switching at 50 km/h");

        Car hybridCar = factory.createCar(CarFactory.EngineType.HYBRID);
        hybridCar.start();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.brake();
        hybridCar.brake();
        hybridCar.brake();
        hybridCar.brake();
        hybridCar.stop();

        section("4. ENGINE REPLACEMENT via factory");

        Car swapCar = factory.createCar(CarFactory.EngineType.GAS);
        swapCar.start();
        swapCar.accelerate();
        swapCar.brake();
        swapCar.stop();

        factory.replaceEngine(swapCar, CarFactory.EngineType.ELECTRIC);
        swapCar.start();
        swapCar.accelerate();
        swapCar.brake();
        swapCar.stop();

        section("5. GUARD CLAUSES — edge cases");
        Car guardCar = factory.createCar(CarFactory.EngineType.GAS);

        System.out.println("-- Accelerate before start --");
        guardCar.accelerate();

        System.out.println("\n-- Stop before start --");
        guardCar.stop();

        guardCar.start();

        System.out.println("\n-- Try to stop while moving --");
        guardCar.accelerate();
        guardCar.stop();

        System.out.println("\n-- Reach max speed (200 km/h) --");
        for (int i = 0; i < 10; i++) guardCar.accelerate();

        System.out.println("\n-- Try to replace engine while running --");
        factory.replaceEngine(guardCar, CarFactory.EngineType.HYBRID);

        System.out.println("\n-- Brake all the way to 0 then stop --");
        for (int i = 0; i < 11; i++) guardCar.brake();
        guardCar.stop();

        System.out.println("\n" + DIVIDER);
        System.out.println("  All scenarios completed successfully.");
        System.out.println(DIVIDER);
    }

    private static void section(String title) {
        System.out.println("\n" + DIVIDER);
        System.out.println("  " + title);
        System.out.println(DIVIDER);
    }
}
