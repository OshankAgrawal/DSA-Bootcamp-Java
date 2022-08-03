import java.util.Scanner;
public class Cgpa{
    public static void main(String[] args) {
        System.out.print("Enter number of subjects: ");
        Scanner i = new Scanner(System.in);
        int num = i.nextInt();
        int sum = 0;
        for (int j = 0; j != num; j+=1){
            System.out.print("Enter your score: ");
            Scanner k = new Scanner(System.in);
            int score = k.nextInt();
            sum += score;
        }
        double total = sum/num;
        System.out.print("Your CGPA is: "+total);
    }
}
