import java.util.Scanner;
import java.util.Random;

public class main5 {
    public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         Random random = new Random();

         int randomNumber = random.nextInt(1000, 9999 + 1);
        System.out.println("enter the password: ");
        int password = scanner.nextInt();

        while(password != randomNumber){
            System.out.println("wrong password!try again");
            password =scanner.nextInt();
            if(password<randomNumber){
                System.out.println("too low");

            }
            else if(password>randomNumber){
                System.out.println("too high");
            }
            else{
                System.out.println("access granted!");
            }
        }
        System.out.println("access granted!");

        scanner.close();
    }
}
