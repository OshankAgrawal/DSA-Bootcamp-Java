import java.util.Scanner;
public class Reverse_String{
    public static void main(String[] args) {
        System.out.print("Enter a string: ");
        Scanner i = new Scanner(System.in);
        String str = i.nextLine();
        int i = 0;
        int j = str.length() -1;
        while (i<j){
            i, j = j, i
        }
    }
}
