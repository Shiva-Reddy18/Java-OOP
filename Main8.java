interface GPS{
    void location();
}

interface Internet{
    void connect();
}

class SmartWatch implements GPS,Internet{
    public void location(){
        System.out.println("showing location");
    }

    public void connect(){
        System.out.println("connected to internet");
    }
}

public class Main8{
    public static void main(String[] args){
        SmartWatch sw=new SmartWatch();
        sw.location();
        sw.connect();
    }
}
