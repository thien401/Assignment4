
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise3 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a Year: ");
        int n=Integer.parseInt(s.nextLine());
        if((n%4)==0&&!((n%100)==0)||(n%400)==0){
            System.out.println(n+" is a leap year");
        }
        else System.out.println(n+" is not a leap year");
    }
}
