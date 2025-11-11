package ma.enset;

public abstract class FileSystemNode {

    public String name;
    public int level;

    public FileSystemNode(String name) {
        this.name = name;
    }

    public abstract void print();
}
