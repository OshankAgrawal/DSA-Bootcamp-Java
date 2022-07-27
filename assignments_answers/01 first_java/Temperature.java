import java.util.Scanner;
public class Temperature{
    public static void main(String[] args) {
        System.out.print("Please enter temperature in C: ");
        Scanner i = new Scanner(System.in);
        float tempC = i.nextFloat();
        float tempF = (tempC * 9/5) + 32;
        System.out.println(tempF);

    }
}
