package design_patterns_lab.services;

import design_patterns_lab.models.Paragraph;

public class AlignRight implements AlignStrategy {
    @Override
    public void render(Paragraph paragraph) {
        System.out.println("Align Right: " + paragraph.getText());
    }
}