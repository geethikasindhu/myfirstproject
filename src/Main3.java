import java.util.Scanner;
public class Main3 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("what item would you like to buy?: ");
        String name = scanner.nextLine();

        System.out.print("what is the price for each?: ");
        double price = scanner.nextDouble();

        System.out.print("how many would you like?: ");
        int num = scanner.nextInt();

        double total = price*num;


        System.out.println("\nyou have brought " + num +" pizza/s");
        System.out.print("your total is $" + total);

       scanner.close();
    }
}

