import java.util.Scanner;
public class main4 {
    public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);

         int bill=0;
         boolean validInput = true;

        System.out.print("enter the no of electricity units consumed: ");
        int unit = scanner.nextInt();

        System.out.print("enter your customer type (R/C): ");
        char customer = scanner.next().toUpperCase().charAt(0);

        if(unit<0){
            System.out.println("invalid");
            validInput = false;
        }

        switch(customer){
            case 'R'-> bill= unit * 5;
            case 'C'-> bill= unit * 8;
            default ->{
                System.out.println("invalid");
                validInput = false;
            }


        }
        if(validInput){
            System.out.println(bill);
        }

        scanner.close();

    }

}
