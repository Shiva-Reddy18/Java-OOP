abstract class Device{
    abstract void turnOn();
}

interface WifiEnabled{
    void connectWifi();
}

interface VoiceControlled{
    void voiceCommand();
}

class SmartLight extends Device implements WifiEnabled,VoiceControlled{
    void turnOn(){
        System.out.println("light turned on");
    }

    public void connectWifi(){
        System.out.println("wifi connected");
    }

    public void voiceCommand(){
        System.out.println("voice control activated");
    }
}

public class Main12{
    public static void main(String[] args){
        SmartLight sl=new SmartLight();
        sl.turnOn();
        sl.connectWifi();
        sl.voiceCommand();
    }
}
