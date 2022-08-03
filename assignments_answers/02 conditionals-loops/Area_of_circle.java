import java.util.Scanner;
public class Area_of_circle{
    public static void main(String[] args){
        System.out.print("Enter a radius: ");
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        double area = 3.14*(num*num);
        System.out.print("The Area of circle is: "+area);
    }
}
