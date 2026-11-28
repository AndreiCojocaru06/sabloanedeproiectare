package design_patterns_lab.services;

import design_patterns_lab.models.Paragraph;

public class AlignCenter implements AlignStrategy {
    @Override
    public void render(Paragraph paragraph) {
        System.out.println("Align Center: " + paragraph.getText());
    }
}