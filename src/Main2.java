import java.util.Scanner;
 public class Main2 {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);

         System.out.print("enter the width: ");
         Double width = scanner.nextDouble();

         System.out.print("enter the length: ");
         Double length = scanner.nextDouble();

         Double area = width*length;

         System.out.print("the area is " + area + " cm^2");

        scanner.close();

     }
}