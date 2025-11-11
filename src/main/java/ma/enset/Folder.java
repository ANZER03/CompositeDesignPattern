package ma.enset;

import java.util.ArrayList;

public class Folder extends FileSystemNode {
    public ArrayList<FileSystemNode> children = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    @Override
    public void print() {
        String tabs = "";
        for (int i = 0; i < level; i++) {
            tabs = tabs + "\t";
        }
        System.out.println(tabs+"/"+name);
        for (FileSystemNode child : children) {
            child.print();
        }
    }

    public FileSystemNode addChild(FileSystemNode child) {
        child.level = this.level + 1;
        this.children.add(child);
        return child;
    }

    public FileSystemNode removeChild(FileSystemNode child) {
        this.children.remove(child);
        return child;
    }
}
