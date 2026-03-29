import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = scanner.nextLine();

        String result = input.replace(" ", "");

        System.out.println("Строка без пробелов: " + result);
    }
}