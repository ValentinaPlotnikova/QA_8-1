import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        int[] array = new int[10];
        Random random = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(101);
        }

        System.out.print("Массив: ");
        for (int num : array) {
            System.out.print(num + " ");
        }

        int max = array[0];
        for (int num : array) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("\nМаксимальное число: " + max);
    }
}