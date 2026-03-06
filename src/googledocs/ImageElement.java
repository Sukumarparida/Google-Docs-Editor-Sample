package googledocs;

public class ImageElement implements DocumentElement{
    private String imagepath;

    public ImageElement(String imagepath) {
        this.imagepath = imagepath;
    }

    @Override
    public String render() {
        return "[image: " + imagepath + "]";
    }
}
