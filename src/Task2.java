import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму в долларах: ");
        double dollars = scanner.nextDouble();

        double rate = 0.85;
        double euros = dollars * rate;

        System.out.println("Сумма в евро: " + euros);
    }
}