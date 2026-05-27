package com.learn.patterns.factory;

public interface DocumentExporter {
    void exportHeader();

    void exportContent(String content);

    void exportFooter();
}
