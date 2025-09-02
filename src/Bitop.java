public class Bitop {
    public static void main(String[] args){

        int n=4;
        int g =6;
        int f = 9;
          n=n |8;
          g>>=1;
          f>>=5;
          f<<=4;
          n=n^f;
        System.out.println("n:" +n);
        System.out.println("g:" +g);
        System.out.println("f:" +f);
    }
}
