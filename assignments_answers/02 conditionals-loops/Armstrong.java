import java.util.Scanner;
public class Armstrong{
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int number = i.nextInt();
        boolean b = arm(number);
        System.out.print(b);
    }

        static boolean arm(int number){
            int original = number;
            int sum = 0;

            while(number>0){
                int rem = number%10;
                int pow = rem*rem*rem;
                sum += pow;
                number = number/10;
            }
            return (sum == original);
        }
}
