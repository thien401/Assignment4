
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise7 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int n=Integer.parseInt(s.nextLine());
        System.out.print("Enter the second number: ");
        int n1=Integer.parseInt(s.nextLine());
        System.out.print("Enter the third number: ");
        int n2=Integer.parseInt(s.nextLine());
        if(n>=n1&&n>=n2){
            System.out.println(n+" is the largest number");
        }
        else if(n1>=n&&n1>=n2){
            System.out.println(n1+" is the largest number");
        }
        else if(n2>=n&&n2>=n1){
            System.out.println(n2+" is the largest number");
        }
    }
}
