package googledocs;

public class DocumentEditorClient {


    public static void main(String[] args){
        Document document = new Document();
        Persistence persistence = new SaveToFile();
        DocumentEditor editor =new DocumentEditor(document , persistence);
        editor.addText("hello world");
        editor.newLine();
        editor.addimage("picture.jpg");
        editor.newLine();
        editor.addtab();

        System.out.print(editor.renderdocumet());
        editor.saveDocument();
    }

}
