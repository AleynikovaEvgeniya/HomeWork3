public final class Airplane extends Transport {
    public Airplane(String name, Engine engine) {
        super(name, engine);
    }

    @Override
    public void move() {
        System.out.println(name + " летит по воздуху.");
    }
}
