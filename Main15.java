abstract class StorageService{
    abstract void uploadFile();
}

interface Security{
    void encrypt();
}

interface Backup{
    void backupData();
}

class GoogleDrive extends StorageService implements Security,Backup{
    void uploadFile(){
        System.out.println("file uploaded");
    }

    public void encrypt(){
        System.out.println("file encrypted");
    }

    public void backupData(){
        System.out.println("backup completed");
    }
}

public class Main15{
    public static void main(String[] args){
        GoogleDrive gd=new GoogleDrive();
        gd.uploadFile();
        gd.encrypt();
        gd.backupData();
    }
}
