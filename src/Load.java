public class Load {
    String fname;
    String lname;
    int age;
    String prof;

    Load fload (String fname,String lname,int age,String prof){
        this.fname= fname;
        this.lname=lname;
        this.age=age;
        this.prof= prof;
        return this;
    }
    Load fload(String fn,String ln){
        fname=fn;
        lname=ln;
        return this;
    }
    Load fload(String fnme,String lnme,String pr){
        fname=fnme;
        lname=lnme;
        prof=pr;
        return this;
    }
    Load fload(String fna,String lna, int ag){
        fname=fna;
        lname=lna;
        age=ag;
        return this;
    }
    void print(){
        System.out.println(fname+"  "+lname+"  "+age+"  "+prof);
        System.out.println("  ");
    }
    public static void main(String arg[]){

        Load loads = new Load();
        System.out.println("value supply");
        System.out.println();
        loads.fload("gaurav","kumar",24,"Engg...");
        loads.print();
        loads.fload("kshyap","Harsh");
        loads.print();
        loads.fload("patel","Aakash","Sachin");
        loads.print();
        loads.fload("nakul","hello","hiiiii");
        loads.print();
    }
}
