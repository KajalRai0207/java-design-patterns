package com.learn.patterns.factory;

public class FactoryPatternDemo {
    public static void main(String[] args) {
        String content = "Hello World!";

        System.out.println("--- PDF Export ---");
        ExporterFactory exporterFactory = new PDFExporterFactory();
        exporterFactory.export(content);
        System.out.println();

        System.out.println("--- Word Export ---");
        exporterFactory = new WordExporterFactory();
        exporterFactory.export(content);
        System.out.println();

        System.out.println("--- HTML Export ---");
        exporterFactory = new HTMLExporterFactory();
        exporterFactory.export(content);

    }

}
