package com.grupo8;

import java.util.ArrayList;
import java.util.List;

interface FileSystemComponent {
    String getName();
    long getSize();
    void display(String indentation);
    void add(FileSystemComponent component);
    void remove(FileSystemComponent component);
}


// LEAF
class File implements FileSystemComponent {
    private final String name;
    private final long size;

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void display(String indentation) {
        System.out.println(indentation + "- " + name + " (" + formatSize(size) + ")");
    }

    @Override
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Arquivo não pode conter componentes.");
    }

    @Override
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Arquivo não pode conter componentes.");
    }

    private String formatSize(long bytes) {
        return String.format("%.1f MB", bytes / (1024.0 * 1024.0));
    }
}


// COMPOSITE
class Directory implements FileSystemComponent {
    private final String name;
    private final List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemComponent component : components) {
            total += component.getSize();
        }
        return total;
    }

    @Override
    public void display(String indentation) {
        System.out.println(indentation + name + "/");
        for (FileSystemComponent component : components) {
            component.display(indentation + "   ");
        }
    }

    @Override
    public void add(FileSystemComponent component) {
        components.add(component);
    }

    @Override
    public void remove(FileSystemComponent component) {
        components.remove(component);
    }

    public List<FileSystemComponent> getComponents() {
        return components;
    }
}


// MAIN
public class compositeApply {
    public static void main(String[] args) {
        long MB = 1024 * 1024;

        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        Directory fotos = new Directory("fotos");
        Directory familia = new Directory("familia");

        File projeto = new File("projeto.pdf", 2 * MB);
        File relatorio = new File("relatorio.docx", 1 * MB);
        File vacacao = new File("vacacao.jpg", 3 * MB);
        File casal = new File("casal.jpg", 2 * MB);
        File filhos = new File("filhos.jpg", 1 * MB);
        File readme = new File("readme.txt", MB / 2);

        docs.add(projeto);
        docs.add(relatorio);

        familia.add(casal);
        familia.add(filhos);

        fotos.add(vacacao);
        fotos.add(familia);

        root.add(docs);
        root.add(fotos);
        root.add(readme);

        System.out.println("=== Estrutura de Arquivos ===");
        root.display("");

        System.out.println();
        System.out.println("Tamanho total: " + formatSize(root.getSize()));
        System.out.println("Tamanho da pasta 'docs': " + formatSize(docs.getSize()));
        System.out.println("Tamanho da pasta 'familia': " + formatSize(familia.getSize()));
    }

    private static String formatSize(long bytes) {
        return String.format("%.1f MB", bytes / (1024.0 * 1024.0));
    }
}