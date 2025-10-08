public final class Car extends Transport {
    public Car(String name, Engine engine) {
        super(name, engine);
    }

    @Override
    public void move() {
        System.out.println(name + " едет по дороге.");
    }
}
