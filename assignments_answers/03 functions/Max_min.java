import java.util.Scanner;
public class Max_min{
    public static void main(String[] args) {
        System.out.print("Enter first number: ");
        Scanner i = new Scanner(System.in);
        int num1 = i.nextInt();
        System.out.print("Enter second number: ");
        Scanner j = new Scanner(System.in);
        int num2 = j.nextInt();
        System.out.print("Enter third number: ");
        Scanner k = new Scanner(System.in);
        int num3 = k.nextInt();
        int d = Max(num1, num2, num3);
        int e = Min(num1, num2, num3);
        System.out.print("The max number is: "+d+" The mininum number is: "+e);
    }
    static int Max(int a, int b, int c) {
        int m = a;
        if (a<b){
            m = b;
        }
        if (b<c) {
            m = c;
        }
        if (a>c) {
            m = a;
        }
        return (m);
    }
    static int Min(int a, int b, int c){
        int m = a;
        if (a>b){
            m = b;
        }
        if (b>c) {
            m = c;
        }
        if (a<c) {
            m = a;
        }
        return (m);
    }
}
