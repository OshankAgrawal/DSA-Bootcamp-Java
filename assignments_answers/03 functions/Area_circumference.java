import java.util.Scanner;
public class Area_circumference{
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner i = new Scanner(System.in);
        int radius = i.nextInt();
        area(radius);
        circumference(radius);
    }
    static void area(int a) {
        double area  = 3.14*(a*a);
        System.out.println("The area is: "+area);
    }
    static void circumference(int a) {
        double c = 2*3.14*a;
        System.out.println("The circumference is: "+c);
    }
}
