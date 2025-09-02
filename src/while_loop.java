public class while_loop {
    public static void main(String[] args){

        int fat,gat,hot,sum;
        String hello = "hi";
        fat =9;
        gat = 5;
        hot = 4;
        while (gat <= fat) {
            System.out.println("series :" + hello);
            sum = gat + hot;
            gat = hot;
            hot = sum;
        }
    }
}
