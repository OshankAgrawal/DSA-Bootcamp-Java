import java.util.Scanner;
public class Area_of_triangle{
    public static void main(String[] args){
        System.out.print("Enter height value: ");
        Scanner i = new Scanner(System.in);
        double height = i.nextDouble();
        System.out.print("Enter base value: ");
        Scanner j = new Scanner(System.in);
        double base = j.nextDouble();
        double area = 0.5*(base*height);
        System.out.println("The area of the triangle is: "+ area);
    }
}
