abstract class Appliance{
    abstract void turnOn();

    void powerSource(){
        System.out.println("Powered by electricity");
    }
}

class Fan extends Appliance{
    void turnOn(){
        System.out.println("Fan is turning on");
    }
}

public class Main1{
    public static void main(String[] args){
        Fan f=new Fan();
        f.turnOn();
        f.powerSource();
    }
}
