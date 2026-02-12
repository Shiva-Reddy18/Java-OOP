interface Remote{
    void pressButton();
}

class TV implements Remote{
    public void pressButton(){
        System.out.println("tv is on");
    }
}

public class Main3{
    public static void main(String[] args){
        TV t=new TV();
        t.pressButton();
    }
}
