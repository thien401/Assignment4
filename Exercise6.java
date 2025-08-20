
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise6 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter your grade: ");
        double n=Double.parseDouble(s.nextLine());
        if(n>=9.0){
            System.out.println("Excellent");
        }
        else if(n>=8.0){
            System.out.println("Good");
        }
        else if(n>=6.5){
            System.out.println("Fair");
        }
        else if(n>=5.0){
            System.out.println("Average");
        }
        else if(n<5.0){
            System.out.println("Fail");
        }
    }
}
