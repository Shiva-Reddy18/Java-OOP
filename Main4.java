abstract class Account{
    String holderName;

    Account(String holderName){
        this.holderName=holderName;
    }
}

class SavingsAccount extends Account{
    double balance;

    SavingsAccount(String holderName,double balance){
        super(holderName);
        this.balance=balance;
    }

    void display(){
        System.out.println("name: "+holderName);
        System.out.println("balance: "+balance);
    }
}

public class Main4{
    public static void main(String[] args){
        SavingsAccount s=new SavingsAccount("shiva",10000);
        s.display();
    }
}
