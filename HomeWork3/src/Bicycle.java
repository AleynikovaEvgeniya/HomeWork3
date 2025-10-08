public final class Bicycle extends Transport {
    public Bicycle(String name) {
        super(name, null);
    }

    @Override
    public void move() {
        System.out.println(name + " едет по дороге (без двигателя, крути педали).");
    }
}
