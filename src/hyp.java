import java.util.Scanner;
public class hyp {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print ("enter the radius: ");
        double r = scanner.nextInt();

        double circumference = 2*Math.PI*r;
        double area = Math.PI*Math.pow(r, 2);
        double volume = (4.0/3.0)*Math.PI*Math.pow(r, 3);

        System.out.println("the circumfrence is: " + circumference + "cm");
        System.out.println("he area is: " + area + "cm²");
        System.out.println("the volume is: " + volume + "cm³");





        scanner.close();
    }
}
