import java.util.Scanner;

public class Area_of_Rectangle{
    public static void main(String[] args){
        System.out.print("Enter first side: ");
        Scanner i = new Scanner(System.in);
        double a = i.nextDouble();
        System.out.print("Enter second side: ");
        Scanner j = new Scanner(System.in);
        double b = j.nextDouble();
        double area = b*a;
        System.out.println("The area of the rectangle is: "+ area);
    }
}
