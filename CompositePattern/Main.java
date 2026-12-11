package CompositePattern;

public class Main {
    public static void main(String[] args) {
        File file1 = new File("file1.txt", 100);
        File file2 = new File("file2.txt", 200);
        File file3 = new File("file3.txt", 300);

        Folder folder1 = new Folder("folder1");
        folder1.addComponent(file2);

        Folder rootFolder = new Folder("DesignPatternsProject");
        rootFolder.addComponent(file1);
        rootFolder.addComponent(file3);
        rootFolder.addComponent(folder1);

        rootFolder.showDetails("");
    }
}
