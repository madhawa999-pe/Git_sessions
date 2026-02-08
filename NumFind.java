import java.util.Scanner;

public class NumFind {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even");
            System.out.println("Even");
            System.out.println("This is a even number");

        } else {
            System.out.println(num + " is Odd");
            System.out.println("ODD");
        }


        sc.close();
    }
}
