abstract class Test{
    abstract void startTest();
}

interface Result{
    void showResult();
}

class OnlineTest extends Test implements Result{
    void startTest(){
        System.out.println("test started");
    }

    public void showResult(){
        System.out.println("result displayed");
    }
}

public class Main10{
    public static void main(String[] args){
        OnlineTest ot=new OnlineTest();
        ot.startTest();
        ot.showResult();
    }
}
