public sealed abstract class Transport permits Car, Airplane, Ship, Bicycle {
    protected final String name;
    protected final Engine engine;

    public Transport(String name, Engine engine) {
        this.name = name;
        this.engine = engine;
    }

    public abstract void move();

    public void printInfo() {
        System.out.println("Тип: " + getClass().getSimpleName());
        System.out.println("Название: " + name);
        if (engine != null) {
            engine.printInfo();
        } else {
            System.out.println("Без двигателя");
        }
    }
}
