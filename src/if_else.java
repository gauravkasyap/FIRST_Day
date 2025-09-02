import java.util.Scanner;

public class if_else {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("month:");
        int month = sc.nextInt();

        String season;

        if ( month==12 || month==1 || month==2){

            season ="winter";
        } else if ( month==3 || month==4 || month==5) {

            season ="spring";
        } else if ( month==6 || month==7 || month==8) {

            season ="Summer";
        } else if ( month==9 || month==10 || month==11) {

            season ="Autumn";
        }else {
            season ="invalid month";
        }
        System.out.println("season:"+ season);
    }
}
