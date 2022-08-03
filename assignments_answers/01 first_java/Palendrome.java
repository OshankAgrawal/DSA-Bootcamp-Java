import java.util.Scanner;

public class Palendrome{
    public static void main(String[] args){
        System.out.print("Enter a word: ");
        Scanner i = new Scanner(System.in);
        String str = i.nextLine();
        int a = 0;
        int count = 0;
        int b = str.length()-1;
        while (a<b){
            if (str.charAt(a) != str.charAt(b)){
                System.out.println("Its not a Palendrome");
                count +=1;
                break;
            }
            else{
                a+=1;
                b-=1;
            }
        }
        if (count == 0){
            System.out.println("Its a Palendrome");
        }
    }
}
