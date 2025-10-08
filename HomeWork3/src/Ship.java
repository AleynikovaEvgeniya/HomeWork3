public final class Ship extends Transport {
    public Ship(String name, Engine engine) {
        super(name, engine);
    }

    @Override
    public void move() {
        System.out.println(name + " плывёт по воде.");
    }
}
