interface Image{
    void display();
}
class RealImage implements Image{
    private String filename;
    public RealImage(String filename){
        this.filename = filename;
        LoadFromServer();
    }
    private void LoadFromServer(){
        System.out.println("Loading Image from remote server:"+filename);
    }
    @Override 
    public void display(){
        System.out.println("Displaying image:"+filename);
    }
}
class ProxyImage implements Image{
    private RealImage realimage;
    private String filename;
    public ProxyImage(String filename){
        this.filename = filename;
    }
    @Override
    public void display(){
        if(realimage == null){
            realimage = new RealImage(filename);
        }
        realimage.display();
    }
}
public class ProxyPatternExample{
    public static void main(String[] args){
        Image image = new ProxyImage("smaple.jpg");
        System.out.println("First call...");
        image.display();
        System.out.println("Second call....");
        image.display();
    }
}