package design_patterns_lab.services;

import design_patterns_lab.models.Paragraph;

public interface AlignStrategy {
    void render(Paragraph paragraph);
}