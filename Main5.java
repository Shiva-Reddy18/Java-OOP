interface Printer{
    void print();
    void scan();
}

class OfficePrinter implements Printer{
    public void print(){
        System.out.println("printing document");
    }

    public void scan(){
        System.out.println("scanning document");
    }
}

public class Main5{
    public static void main(String[] args){
        OfficePrinter op=new OfficePrinter();
        op.print();
        op.scan();
    }
}
