package Proxy.virtual;

public class VirtualImageProxy implements ImageComponent {
    private final String url;
    private HighResImage realImage;

    public VirtualImageProxy(String url) {
        this.url = url;
    }

    @Override
    public void display() {
        if (realImage == null) {
            System.out.println("[VIRTUAL PROXY] First access -> instantiating real image.");
            realImage = new HighResImage(url);
        }
        realImage.display();
    }  
}
