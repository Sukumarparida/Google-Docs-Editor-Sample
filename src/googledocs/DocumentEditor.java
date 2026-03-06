package googledocs;

public class DocumentEditor {
    private Document document;
    private Persistence storage;
    private String  renderdocumet = "";

    public DocumentEditor(Document document, Persistence storage) {
        this.document = document;
        this.storage = storage;
    }
    public void addText(String text){
        document.addelement(new TextElement(text));
    }
    public void addimage(String imagepath){
        document.addelement(new ImageElement(imagepath));
    }
    public void newLine(){
        document.addelement(new NewLineElement());

    }
    public void addtab(){
        document.addelement(new NewTabElement());
    }
    public String renderdocumet(){
        if(renderdocumet.isEmpty()){
            renderdocumet=document.render();
        }
        return renderdocumet;
    }
    public void saveDocument(){
        storage.Save(renderdocumet);
    }
}
