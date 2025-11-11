package ma.enset;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.addChild(new File("app.java"));
        root.addChild(new File("app2.java"));
        Folder docs_folder = (Folder) root.addChild(new Folder("Docs"));
        docs_folder.addChild(new File("Docs1.java"));
        Folder test_folder = (Folder) docs_folder.addChild(new Folder("Test"));
        test_folder.addChild(new File("Test.java"));
        test_folder.addChild(new File("Test2.java"));
        root.print();
    }
}