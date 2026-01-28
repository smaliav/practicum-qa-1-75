import java.util.Scanner;

public class ParkingSystem {
    final static int FLOORS_NUMBER = 3;
    final static int PARKING_SIZE = 10;

    Floor[] floors;
    Scanner scanner;

    ParkingSystem(Scanner newScanner) {
        scanner = newScanner;
        floors = new Floor[FLOORS_NUMBER];
        for (int i = 0; i < FLOORS_NUMBER; i++) {
            floors[i] = new Floor();
        }
    }

    ParkingSystem() {
        new ParkingSystem(new Scanner(System.in));
    }

    void park() {
        System.out.println("Введите номер этажа:");
        int floorIndex = scanner.nextInt() - 1;
        if (floorIndex < 0 || floorIndex > FLOORS_NUMBER - 1) {
            System.out.println("Такого этажа нет!");
            return;
        }

        System.out.println("Введите номер парковочного места:");
        int placeIndex = scanner.nextInt() - 1;
        if (placeIndex < 0 || placeIndex > PARKING_SIZE - 1) {
            System.out.println("Такого парковочного места нет!");
            return;
        }

        String regNumber = floors[floorIndex].parking[placeIndex];
        if (regNumber != null) {
            System.out.println("Это парковочное место уже занято! Выберите другое.");
            return;
        }

        System.out.println("Введите регистрационный номер автомобиля:");
        regNumber = scanner.next();
        floors[floorIndex].parking[placeIndex] = regNumber;
        System.out.println("Автомобиль " + regNumber + " был припаркован на место " + (placeIndex + 1));
    }

    void unpark() {
        System.out.println("Введите номер этажа:");
        int floorIndex = scanner.nextInt() - 1;
        if (floorIndex < 0 || floorIndex > FLOORS_NUMBER - 1) {
            System.out.println("Такого этажа нет!");
            return;
        }

        System.out.println("Введите номер парковочного места:");
        int placeIndex = scanner.nextInt() - 1;
        if (placeIndex < 0 || placeIndex > PARKING_SIZE - 1) {
            System.out.println("Такого парковочного места нет!");
            return;
        }

        String regNumber = floors[floorIndex].parking[placeIndex];
        if (regNumber == null) {
            System.out.println("Парковочное место не занято!");
            return;
        }
        floors[floorIndex].parking[placeIndex] = null;
        System.out.println("Автомобиль " + regNumber + " был снят с парковочного места " + (placeIndex + 1));
    }

    void show() {
        for (int i = 0; i < FLOORS_NUMBER; i++) {
            System.out.println("Этаж №" + (i + 1));
            floors[i].show();
            System.out.println();
        }
    }
}
