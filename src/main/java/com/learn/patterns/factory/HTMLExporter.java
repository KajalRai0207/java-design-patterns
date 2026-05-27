package com.learn.patterns.factory;

public class HTMLExporter implements DocumentExporter {
    @Override
    public void exportHeader() {
        System.out.println("<html><body>");
    }

    @Override
    public void exportContent(String content) {
        System.out.println("<p>" + content + "</p>");
    }

    @Override
    public void exportFooter() {
        System.out.println("</body></html>");
    }
}
