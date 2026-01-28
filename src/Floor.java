public class Floor {
    String[] parking;

    Floor() {
        parking = new String[ParkingSystem.PARKING_SIZE];
    }

    void show() {
        for (int i = 0; i < parking.length; i++) {
            String regNumber = parking[i];
            if (regNumber == null) {
                regNumber = "Свободное";
            }
            System.out.println((i + 1) + ". " + regNumber);
        }
    }
}
