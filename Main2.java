abstract class Transport{
    abstract void fare();
}

class Bus extends Transport{
    void fare(){
        System.out.println("bus fare is 50");
    }
}

public class Main2{
    public static void main(String[] args){
        Bus b=new Bus();
        b.fare();
    }
}
