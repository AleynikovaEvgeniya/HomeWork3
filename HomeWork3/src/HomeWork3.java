import java.util.Scanner;


public class HomeWork3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Transport transport = null;
        System.out.println("Выберите вид транспорта:");
        System.out.println("1 - Автомобиль");
        System.out.println("2 - Самолёт");
        System.out.println("3 - Корабль");
        System.out.println("4 - Велосипед");

        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Введите название: ");
        String name = sc.nextLine();

        switch (choice) {
            case 1:
                transport = new Car(name, new Engine(150, FuelType.GASOLINE));
                break;
            case 2:
                transport = new Airplane(name, new Engine(1000, FuelType.DIESEL));
                break;
            case 3:
                transport = new Ship(name, new Engine(500, FuelType.DIESEL));
                break;
            case 4:
                transport = new Bicycle(name);
                break;
            default:
                System.out.println("Ошибка выбора");
                System.exit(1);
        }

        transport.printInfo();
        transport.move();
    }


}
