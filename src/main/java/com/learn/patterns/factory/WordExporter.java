package com.learn.patterns.factory;

public class WordExporter implements DocumentExporter {
    @Override
    public void exportHeader() {
        System.out.println("Opening Word document...");
    }

    @Override
    public void exportContent(String content) {
        System.out.println(content);
    }

    @Override
    public void exportFooter() {
        System.out.println("Closing Word document.");
    }
}
