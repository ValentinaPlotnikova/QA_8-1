import java.util.Arrays;

public class Task4 {
    public static void main(String[] args) {
        int[][] array = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                array[i][j] = (int)(Math.random() * 100);
            }
        }

        System.out.println("До сортировки:");
        for (int i = 0; i < 5; i++) {
            System.out.println(Arrays.toString(array[i]));
        }

        for (int i = 0; i < 5; i++) {
            Arrays.sort(array[i]);
        }

        System.out.println("\nПосле сортировки:");
        for (int i = 0; i < 5; i++) {
            System.out.println(Arrays.toString(array[i]));
        }

        System.out.println("\nВывод:");
        for (int i = 0; i < 5; i++) {
            System.out.println("array[" + i + "][" + i + "] = " + array[i][i]);
        }
    }
}