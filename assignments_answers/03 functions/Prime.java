import java.util.Scanner;
public class Prime{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int number = i.nextInt();
        String a = prime(number);
        System.out.print(a);
    }
    static String prime(int n){
        if (n == 0 || n == 1){
            System.out.print("Enter a bigger number");
        }
        else{
            int a = n/2;
            for (int j = 2; j != a+1; j+=1) {
                if (n%j == 0) {
                    return ("This is not a prime number");
                }
            }
        }
        return ("This is a prime number");
    }
}
