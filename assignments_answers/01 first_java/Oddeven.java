// Write a program to print whether a number is even or odd
// also take input from the user
import java.util.Scanner;

public class Oddeven{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int number = i.nextInt();
        if (number % 2 == 0){
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }
    }
}
