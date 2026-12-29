import java.util.Scanner;
public class compInt {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the principal amount: ");
       int P = scanner.nextInt();

        System.out.println("enter the interest rate(in %): ");
        double r = scanner.nextInt() / 100.0;

        System.out.println("enter th eno of times compounded per year: ");
        int n = scanner.nextInt();

        System.out.println("enter the time of years: ");
        int t = scanner.nextInt();

        double amount = P*Math.pow((1+r/n), n*t);
        System.out.println("the amount after" + t + "year is:  $" + amount );

        scanner.close();

    }
}
