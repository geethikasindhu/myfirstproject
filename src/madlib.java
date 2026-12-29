import java.util.Scanner;
public class madlib {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun1;
        String adjective2;
        String noun2;
        System.out.println("enter an adjective: ");
        adjective1 = scanner.nextLine();
        System.out.println("enter an noun: ");
        noun1 = scanner.nextLine();
        System.out.println("enter an adjective: ");
        adjective2 = scanner.nextLine();
        System.out.println("enter an noun: ");
        noun2 = scanner.nextLine();

        System.out.println("the lion is " + adjective1 +" and he met lioness");
        System.out.println("her name is " + noun1);
        System.out.println("the lioness is" + adjective2 + " and cant do her things by herself");
        System.out.println("the lion name is " + noun2);









        scanner.close();
    }

}
