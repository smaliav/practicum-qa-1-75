import java.util.Scanner;

public class Main {
    final static int COMMAND_EXIT = 0;
    final static int COMMAND_PARK = 1;
    final static int COMMAND_UNPARK = 2;
    final static int COMMAND_SHOW = 3;

    /**
     * Напишем парковочную систему для оператора парковки
     * - Поставить автомобиль на парковку
     * - Снять автомобиль с парковки
     * - Посмотреть состояние парковочных мест
     * - Выход
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingSystem parkingSystem = new ParkingSystem(scanner);

        while (true) {
            printMenu();

            int command = scanner.nextInt();

            if (command == COMMAND_PARK) {
                parkingSystem.park();
            } else if (command == COMMAND_UNPARK) {
                parkingSystem.unpark();
            } else if (command == COMMAND_SHOW) {
                parkingSystem.show();
            } else if (command == COMMAND_EXIT) {
                System.out.println("Происходит выход из приложения...");
                break;
            } else {
                System.out.println("Такой команды не существует!");
            }
        }
    }

    static void printMenu() {
        System.out.println("Система управления парковкой. Выберите действие:");
        System.out.println(COMMAND_PARK + ". Поставить автомобиль на парковку");
        System.out.println(COMMAND_UNPARK + ". Снять автомобиль с парковки");
        System.out.println(COMMAND_SHOW + ". Посмотреть состояние парковочных мест на этаже");
        System.out.println(COMMAND_EXIT + ". Выход");
    }
}
