package com.learn.patterns.factory;

abstract class ExporterFactory {
    public abstract DocumentExporter createDocumentExporter();

    void export(String content) {
        DocumentExporter doc = createDocumentExporter();
        doc.exportHeader();
        doc.exportContent(content);
        doc.exportFooter();
    }
}
