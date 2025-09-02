import java.util.Scanner;
public class Book{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your string ");
        String s = input.nextLine();

        System.out.println("Enter your Number");
        int i = input.nextInt();

        System.out.println("Enter your double");
        double d = input.nextDouble();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);


    }
}