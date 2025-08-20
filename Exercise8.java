
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise8 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter X: ");
        double x=Double.parseDouble(s.nextLine());
        System.out.print("Enter Y: ");
        double y=Double.parseDouble(s.nextLine());
        if(x>0&&y>0){
            System.out.println("The point is in the 1st Quadrant");
        }
        else if(x<0&&y>0){
            System.out.println("The point is in the 2nd Quadrant");
        }
        else if(x<0&&y<0){
            System.out.println("The point is in the 3rd Quadrant");
        }
        else if(x>0&&y<0){
            System.out.println("The point is in the 4th Quadrant");
        }
        else if(x==0||y==0){
            System.out.println("The point is on an axis");
        }
    }
}
