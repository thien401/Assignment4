
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise11 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Ax^2+Bx+C: ");
        System.out.print("Enter A: ");
        double a=Double.parseDouble(s.nextLine());
        System.out.print("Enter B: ");
        double b=Double.parseDouble(s.nextLine());
        System.out.print("Enter C: ");
        double c=Double.parseDouble(s.nextLine());
        if(a==0){
            System.out.println("The equation has one root X= "+(-c/b));
        }
        else{
            double d=(b*b-4*a*c);
            if(d<0)System.out.println("The equation has no real roots");
            else if(d==0)System.out.println("The equation has a double root X1=X2= "+(-(b*b)/(2*a)));
            else {
                System.out.println("The equation has two distinct real roots:");
                System.out.println("X1= "+(-(b+Math.sqrt(d))/(2*a)));
                System.out.println("X2= "+(-(b-Math.sqrt(d))/(2*a)));
            }
        }
    }
}
