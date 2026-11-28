package design_patterns_lab.services;

import design_patterns_lab.models.*;

public class GenerateToC implements Visitor {
    private final TableOfContents toc = new TableOfContents();
    private int pageNumber = 1;

    @Override
    public void visitBook(Book book) {
    }

    @Override
    public void visitSection(Section section) {
        toc.addEntry(section.getTitle() + " ....... " + pageNumber);
        pageNumber++;
    }

    @Override
    public void visitTableOfContents(TableOfContents tableOfContents) {
    }

    @Override
    public void visitParagraph(Paragraph paragraph) {
        pageNumber++;
    }

    @Override
    public void visitImageProxy(ImageProxy imageProxy) {
        pageNumber++;
    }

    @Override
    public void visitImage(Image image) {
        pageNumber++;
    }

    @Override
    public void visitTable(Table table) {
        pageNumber++;
    }

    public TableOfContents getToC() {
        return toc;
    }
}