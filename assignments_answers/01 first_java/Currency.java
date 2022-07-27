import java.util.Scanner;

public class Currency{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int num1 = i.nextInt();
        int exchange_price = 80;
        System.out.println("value in rupee is: "+num1*exchange_price);
    }
}
