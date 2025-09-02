import java.util.Scanner;

public class switch_stae {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("month:");
        int v = sc.nextInt();

        switch (v){
            case 1:
            case 2:
            case 3:
                System.out.println(" spring is around the corner");
                break;
            case 4:
            case 5:
            case 7:
                System.out.println(" summer is around the corner");
                break;
        }
    }
}
