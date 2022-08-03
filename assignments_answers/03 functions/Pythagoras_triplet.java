import java.util.Scanner;
public class Pythagoras_triplet{
    public static void main(String[] args){
        System.out.print("Enter first number: ");
        Scanner i = new Scanner(System.in);
        int num1 = i.nextInt();
        System.out.print("Enter second number: ");
        Scanner j = new Scanner(System.in);
        int num2 = j.nextInt();
        System.out.print("Enter third number: ");
        Scanner z = new Scanner(System.in);
        int num3 = z.nextInt();
        istriplet(num1, num2, num3);
    }
    static void istriplet(int n1, int n2, int n3){
        int ma = Max(n1, n2, n3);
        if (ma == n1){
            if ((n1*n1) == (n2*n2)+(n3*n3)){
                System.out.print("They are Pythagoras_triplet");
            }
            else{
                System.out.print("They are not Pythagoras_triplet");
            }
        }
        else if (ma == n2) {
            if ((n2*n2) == (n1*n1)+(n3*n3)){
                System.out.print("They are Pythagoras_triplet");
            }
            else{
                System.out.print("They are not Pythagoras_triplet");
            }
        }
        else{
            if ((n3*n3) == (n2*n2)+(n1*n1)){
                System.out.print("They are Pythagoras_triplet");
            }
            else{
                System.out.print("They are not Pythagoras_triplet");
            }
        }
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
}
