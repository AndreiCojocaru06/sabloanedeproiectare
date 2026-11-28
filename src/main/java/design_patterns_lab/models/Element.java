package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;

public abstract class Element {
    public abstract void print();
    public abstract void accept(Visitor visitor);

    public void add(Element element) {
        throw new UnsupportedOperationException();
    }

    public void remove(Element element) {
        throw new UnsupportedOperationException();
    }

    public Element get(int index) {
        throw new UnsupportedOperationException();
    }
}