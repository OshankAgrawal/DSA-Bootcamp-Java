// Write a program to input principal, time,
// and rate (P, T, R) from the user and
// find Simple Interest.
import java.util.Scanner;


public class Simpleinterest{
    public static void main(String[] args){
        System.out.print("Write Principle: ");
        Scanner i = new Scanner(System.in);
        int principle = i.nextInt();
        System.out.print("Write Time: ");
        Scanner j = new Scanner(System.in);
        int time = j.nextInt();
        System.out.print("Write Rate: ");
        Scanner z = new Scanner(System.in);
        int rate = z.nextInt();
        double k = (principle*rate*time)/100.0;
        System.out.println(k);
    }
}
