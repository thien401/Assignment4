
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise10 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the first side: ");
        int n=Integer.parseInt(s.nextLine());
        System.out.print("Enter the second side: ");
        int n1=Integer.parseInt(s.nextLine());
        System.out.print("Enter the third side: ");
        int n2=Integer.parseInt(s.nextLine());
        if((n+n1)>n2&&(n+n2)>n1&&(n1+n2)>n){
            if(n==n1&&n1==n2&&n2==n){
            System.out.println("This is an equilateral triangle");
        }
        else if(n!=n1&&n1!=n2&&n2!=n){
            System.out.println("This is an scalene triangle");
        }
        else {
            System.out.println("This is an isosceles triangle");
        }
        }
        else System.out.println("These sides cannot form a triangle");
    }
}
