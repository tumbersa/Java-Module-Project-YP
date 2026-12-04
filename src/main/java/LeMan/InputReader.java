package LeMan;

import java.util.Scanner;

public class InputReader {
    final static Scanner scanner = new Scanner(System.in);
    static String getName(int number) {
        String name = "";
        while (name.isEmpty()) {
            System.out.println("— Введите название машины №" + (number + 1) + ":");
            name = scanner.nextLine();
            if (name.isEmpty()) {
                System.out.println("- Неправильный ввод. Имя должно быть не пустое");
            }
        }
        return name;
    }

    static int getVelocity(int number) {
        int velocity = 0;
        boolean isVelocityCorrect = false;
        System.out.println("— Введите скорость машины №" + (number + 1) + ":");
        while (!isVelocityCorrect) {
            try {
                velocity = Integer.parseInt(scanner.nextLine());
                if (velocity < 0 || velocity > 250) {
                    System.out.println("- Неправильный ввод. Число должно быть между 0 и 250");
                } else {
                    isVelocityCorrect = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("- Неправильный ввод. Должно быть целое число");
            }
        }
        return velocity;
    }
}
