package com.learn.patterns.factory;

public class PDFExporter implements DocumentExporter {
    @Override
    public void exportHeader() {
        System.out.println("=== PDF Document ===");
    }

    @Override
    public void exportContent(String content) {
        System.out.println("Content: " + content);
    }

    @Override
    public void exportFooter() {
        System.out.println("=== PDF Footer ===");
    }
}
