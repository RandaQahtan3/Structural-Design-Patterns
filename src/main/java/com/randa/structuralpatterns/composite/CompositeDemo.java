package com.randa.structuralpatterns.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite builds a tree of files and folders while allowing clients to use
 * a file (leaf) and a folder (composite) through the same interface.
 */
public final class CompositeDemo {

    private CompositeDemo() {
    }

    private interface FileSystemItem {
        String name();

        int sizeInKb();

        void print(String indentation);
    }

    /** Leaf. */
    private record StoredFile(String name, int sizeInKb) implements FileSystemItem {
        @Override
        public void print(String indentation) {
            System.out.printf("%s- %s (%d KB)%n", indentation, name, sizeInKb);
        }
    }

    /** Composite. */
    private static final class Folder implements FileSystemItem {
        private final String name;
        private final List<FileSystemItem> children = new ArrayList<>();

        private Folder(String name) {
            this.name = name;
        }

        private Folder add(FileSystemItem item) {
            children.add(item);
            return this;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public int sizeInKb() {
            return children.stream().mapToInt(FileSystemItem::sizeInKb).sum();
        }

        @Override
        public void print(String indentation) {
            System.out.printf("%s+ %s (%d KB total)%n", indentation, name, sizeInKb());
            children.forEach(child -> child.print(indentation + "  "));
        }
    }

    public static void run() {
        FileSystemItem readme = new StoredFile("README.md", 4);
        Folder source = new Folder("src")
                .add(new StoredFile("Main.java", 6))
                .add(new StoredFile("AdapterDemo.java", 8));
        FileSystemItem project = new Folder("structural-patterns")
                .add(readme)
                .add(source);

        project.print("");
        System.out.printf("Uniform size operation on the entire tree: %d KB%n", project.sizeInKb());
        System.out.println("Result: leaves and composites are treated uniformly.");
    }
}

