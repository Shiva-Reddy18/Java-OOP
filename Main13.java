abstract class Transaction{
    abstract void processTransaction(double amount);
}

class Deposit extends Transaction{
    void processTransaction(double amount){
        System.out.println("deposited: "+amount);
    }
}

class Withdraw extends Transaction{
    void processTransaction(double amount){
        System.out.println("withdrawn: "+amount);
    }
}

public class Main13{
    public static void main(String[] args){
        Transaction t;

        t=new Deposit();
        t.processTransaction(5000);

        t=new Withdraw();
        t.processTransaction(2000);
    }
}
