import java.util.Scanner;
public class Factorial{
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner in = new Scanner(System.in);
        int i = in.nextInt();
        int z = 1;
        while (i>= 1){
            z = z*i;
            i -=1;
        }
        System.out.print("The factorial is: "+z);
    }
}
