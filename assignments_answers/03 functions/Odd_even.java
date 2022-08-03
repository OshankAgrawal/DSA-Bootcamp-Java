import java.util.Scanner;
public class Odd_even{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int num = i.nextInt();
        odd_even(num);
    }
    static void odd_even(int a) {
        switch (a%2) {
            case 0:
                System.out.print("Even");
                break;
            default:
                System.out.print("Odd");
                break;
        }
    }
}
