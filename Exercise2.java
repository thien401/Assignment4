
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter your age: ");
        int n=Integer.parseInt(s.nextLine());
        if(n>=60){
            System.out.println("You are a Senior");
        }
        else if(n>=20){
            System.out.println("You are a Adult");
        }
        else if(n>=13){
            System.out.println("You are a Teenager");
        }
        else if(n>0){
            System.out.println("You are a Child");
        }
    }
}
