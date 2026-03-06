package googledocs;

import java.util.ArrayList;
import java.util.List;

public class Document {
    private List<DocumentElement> documentElements = new ArrayList<>();

    public void addelement(DocumentElement element){
        documentElements.add(element);
    }

    public String render(){
        StringBuilder result = new StringBuilder();
        for(DocumentElement element : documentElements){
            result.append(element.render());
        }
        return result.toString();
    }
}
