import java.util.Scanner;
public class CylinderArea {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        int r = input.nextInt();
        System.out.print("Enter the height: ");
        int h = input.nextInt();
        if ( r <= 0 || h <= 0) {
            System.out.print("Error");
        }
        else {
            double area = 2 * Math.PI * Math.pow(r,2) + 2 * Math.PI * r * h;
            System.out.printf("The area of the cylinder: %.1f" ,area);
        }
    }
}