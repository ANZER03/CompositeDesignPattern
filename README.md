# Composite Design Pattern — Simple File System Example

This project demonstrates the Composite design pattern by modeling a simple file system with three main classes:
- FileSystemNode (abstract): common interface for nodes.
- Folder (composite): can contain children (Folders and Files).
- File (leaf): represents a file.

Mermaid class diagram
```mermaid
classDiagram
    class FileSystemNode {
        - String name
        - int level
        + FileSystemNode(String name)
        + void print()
    }
    class Folder {
        - ArrayList~FileSystemNode~ children
        + Folder(String name)
        + void print()
        + FileSystemNode addChild(FileSystemNode child)
        + FileSystemNode removeChild(FileSystemNode child)
    }
    class File {
        + File(String name)
        + void print()
    }
    FileSystemNode <|-- Folder
    FileSystemNode <|-- File
    Folder "1" o-- "*" FileSystemNode : contains
```
