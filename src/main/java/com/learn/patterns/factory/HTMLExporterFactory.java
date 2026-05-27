package com.learn.patterns.factory;

public class HTMLExporterFactory extends ExporterFactory {
    @Override
    public DocumentExporter createDocumentExporter() {
        return new HTMLExporter();
    }
}
