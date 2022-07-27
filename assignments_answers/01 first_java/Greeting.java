import java.util.Scanner;

public class Greeting{
    public static void main(String[] args){
        System.out.print("Write your name: ");
        Scanner i = new Scanner(System.in);
        String name = i.nextLine();
        System.out.println("Hello"+ ' ' + name);
    }
}
