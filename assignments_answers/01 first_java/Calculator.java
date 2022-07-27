import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        System.out.print("Enter a symbol +, -, *, /: ");
        Scanner i = new Scanner(System.in);
        char symbol = i.next().trim().charAt(0);
        System.out.print("Enter first number: ");
        Scanner j = new Scanner(System.in);
        double num1 = j.nextInt();
        System.out.print("Enter second number: ");
        Scanner z = new Scanner(System.in);
        double num2 = z.nextInt();

        if (symbol == '+') {
            System.out.println(num1+num2);
        }
        else if (symbol == '-'){
            //double sub = j-z;
            System.out.println(num1 - num2);
        }
        else if (symbol == '*'){
            //double mul = j*z;
            System.out.println(num1 * num2);
        }
        else{
            //double di = j/z;
            System.out.println(num1 / num2);
        }
    }
}
