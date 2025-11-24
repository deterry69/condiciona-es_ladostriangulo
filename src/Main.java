import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Lado 1: ");
        double l1 = sc.nextDouble();

        System.out.println("Lado 2: ");
        double l2 = sc.nextDouble();

        System.out.println("Lado 3: ");
        double l3 = sc.nextDouble();

        if (l1 == l2 && l2 == l3) {
            System.out.println("Equilátero");
        }
        else if (l1 == l2 || l1 == l3 || l2 == l3) {
            System.out.println("Isósceles");
        }
        else {
            System.out.println("Escaleno");
        }
    }
}