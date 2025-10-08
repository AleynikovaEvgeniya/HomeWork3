public final class Engine {
    private final int power;
    private final FuelType fuelType;

    public Engine(int power, FuelType fuelType) {
        this.power = power;
        this.fuelType = fuelType;
    }

    public void printInfo() {
        System.out.println("Двигатель: " + power + " л.с., топливо: " + fuelType);
    }
}
