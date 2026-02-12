abstract class Vehicle{
    abstract void move();
}

interface Safety{
    void applyBrake();
}

class Car extends Vehicle implements Safety{
    void move(){
        System.out.println("car is moving");
    }

    public void applyBrake(){
        System.out.println("brake applied");
    }
}

public class Main9{
    public static void main(String[] args){
        Car c=new Car();
        c.move();
        c.applyBrake();
    }
}
