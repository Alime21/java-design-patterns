package Proxy.virtual;

public class HighResImage implements ImageComponent {
    private final String url;

    public HighResImage(String url) {
        this.url = url;
        loadFromDiskOrNetwork();
    }

    private void loadFromDiskOrNetwork() {
         System.out.println("[REAL] Loading heavy image from " + url + "...");
    }

    @Override
    public void display() {
        System.out.println("[REAL] Rendering high-res image: " + url);
    }
}
