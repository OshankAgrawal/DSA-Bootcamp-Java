
import java.util.Scanner;

public class Largestnum{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int num1 = i.nextInt();
        System.out.print("Enter a number: ");
        Scanner j = new Scanner(System.in);
        int num2 = j.nextInt();
        if (num1>num2){
            System.out.print(num1+" is greater");
        }
        else{
            System.out.print(num2+" is greater");
        }
    }
}
