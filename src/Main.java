import java.util.Scanner;
 public class Main {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);

         System.out.print("enter your name: ");
         String name = scanner.nextLine();

         System.out.print("enter your age: ");
         int age = scanner.nextInt();

         System.out.print("enter your cgpa: ");
         double gpa = scanner.nextDouble();

         System.out.println("re you a student? (true/false)");
         boolean isStudent = scanner.nextBoolean();


         System.out.println("your name is " + name);
         System.out.println("your age is " + age);
         System.out.println("your cgpa is " + gpa);

         if(isStudent)
             System.out.println("you are enrolled as student");
         else
             System.out.println("you are not enrolled");


         scanner.close();

     }
 }