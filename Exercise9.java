
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise9 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=Integer.parseInt(s.nextLine());
        if(n<0){
            System.out.println("The absolute value is "+(-1*n));
        }
        else System.out.println("The absolute value is "+n);
    }
}
