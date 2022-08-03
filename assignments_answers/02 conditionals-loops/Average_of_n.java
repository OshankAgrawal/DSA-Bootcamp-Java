import java.util.Scanner;
public class Average_of_n{
    public static void main(String[] args) {
        System.out.print("How many entries do you want to do: ");
        Scanner i = new Scanner(System.in);
        int entries = i.nextInt();
        int sum = 0;
        for(int j = 0; j!= entries; j++){
            System.out.print("Enter a number: ");
            Scanner z = new Scanner(System.in);
            int number = z.nextInt();
            sum = sum + number;
        }
        double average = sum/entries;
        System.out.print("The average is: "+ average);
    }
}
