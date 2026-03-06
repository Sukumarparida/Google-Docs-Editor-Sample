package googledocs;

import javax.xml.transform.stream.StreamSource;
import java.io.FileWriter;
import java.io.IOException;

public class SaveToFile implements Persistence{
    @Override
    public void Save(String data) {
        try{
            FileWriter Writer = new FileWriter("document.txt");
            Writer.write(data);
            Writer.close();
            System.out.print("file saved tp document.txt");
        }catch(IOException e){
            System.out.print("unable to read file");
        }

    }
}
