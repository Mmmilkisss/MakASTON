import java.util.Scanner;

public class Equal {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("a: ");
        int a = s.nextInt();
        System.out.print("b: ");
        int b = s.nextInt();
        if (a > b) {
            System.out.println("Строки неидентичны");
        } else if (a < b) {
            System.out.println("Строки неидентичны");
        } else {
            System.out.println("Строки идентичны");
        }

    }
}