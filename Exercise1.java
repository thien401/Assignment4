
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise1 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=Integer.parseInt(s.nextLine());
        if((n%2)==0){
            System.out.println(n+" is a even number");
        }
        else System.out.println(n+" is a odd number");
    }
}
