package com.learn.patterns.factory;

public class PDFExporterFactory extends ExporterFactory {
    @Override
    public DocumentExporter createDocumentExporter() {
        return new PDFExporter();
    }
}
