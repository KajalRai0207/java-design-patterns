package com.learn.patterns.factory;

public class WordExporterFactory extends ExporterFactory {

    @Override
    public DocumentExporter createDocumentExporter() {
        return new WordExporter();
    }
}
