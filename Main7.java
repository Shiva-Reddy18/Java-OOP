interface Notification{
    void send();
}

class EmailNotification implements Notification{
    public void send(){
        System.out.println("email sent");
    }
}

class SMSNotification implements Notification{
    public void send(){
        System.out.println("sms sent");
    }
}

public class Main7{
    public static void main(String[] args){
        Notification n;

        n=new EmailNotification();
        n.send();

        n=new SMSNotification();
        n.send();
    }
}
