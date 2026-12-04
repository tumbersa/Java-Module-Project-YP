package LeMan;

import java.util.ArrayList;

public class LeMan {
    final static int count = 3;
    final static int hours = 24;

    public static void start() {
        printGreetings();
        ArrayList<Car> cars = getCars();
        int maxDistanceIndex = getMaxDistanceIndex(cars);
        System.out.println("Самая быстрая машина: " + cars.get(maxDistanceIndex).name);
    }

    private static void printGreetings() {
        System.out.println(
                """
                Добро пожаловать в программу 24 часа Ле-Мана.
                Вам необходимо будет ввести имена и скорости трех машин.
                По итогам работы программы покажется имя машины, которая преодолела наибольшее расстояние за 24 часа
                """);
    }



    private static int getMaxDistanceIndex(ArrayList<Car> cars) {
        int maxDistance = 0;
        int maxDistanceIndex = 0;
        for (int i = 0; i < count; i++) {
            int curDistance = cars.get(i).velocity * hours;
            if (curDistance > maxDistance) {
                maxDistance = curDistance;
                maxDistanceIndex = i;
            }
        }
        return maxDistanceIndex;
    }

    private static ArrayList<Car> getCars() {
        ArrayList<Car> cars = new ArrayList<Car>();
        for (int i = 0; i < count; i++) {
            String name = InputReader.getName(i);
            int velocity = InputReader.getVelocity(i);
            cars.add(new Car(name, velocity));
        }
        return cars;
    }
}