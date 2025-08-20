
package Lec4_Exercise;
import java.util.Scanner;
public class Exercise4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double n =Double.parseDouble(s.nextLine());
        System.out.print("Enter the second number: ");
        double n1 =Double.parseDouble(s.nextLine());
        System.out.print("Choose an operator: ");
        String n2=s.nextLine();
        switch(n2){
            case "+":System.out.println(n+"+"+n1+"="+(n+n1));break;
            case "-":System.out.println(n+"-"+n1+"="+(n-n1));break;
            case "*":System.out.println(n+"*"+n1+"="+(n*n1));break;
            case "/":{if(n1==0){
                System.out.println("Error");
            }else System.out.println(n+"/"+n1+"="+(n/n1));
            break;}
            default:System.out.println("Error");
        }
    }
}
