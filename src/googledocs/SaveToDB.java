package googledocs;

public class SaveToDB implements Persistence{
    @Override
    public void Save(String data){
        System.out.print("saved to db");
    }
}
