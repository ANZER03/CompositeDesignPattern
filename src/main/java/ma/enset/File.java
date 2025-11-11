package ma.enset;

public class File extends FileSystemNode {

    public File(String name) {
        super(name);
    }


    @Override
    public void print() {
        String tabs ="";
        for (int i = 0; i < super.level; i++) {
            tabs = tabs + "\t";
        }
        System.out.println(tabs+name);
    }
}
