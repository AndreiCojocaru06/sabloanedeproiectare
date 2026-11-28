package design_patterns_lab.models;

public abstract class Element {
    protected Element parent;

    public Element getParent() {
        return parent;
    }

    public void setParent(Element parent) {
        this.parent = parent;
    }

    public abstract void print();

    public void add(Element element) {
        throw new UnsupportedOperationException("Nu se poate adăuga aici.");
    }

    public void remove(Element element) {
        throw new UnsupportedOperationException("Nu se poate șterge de aici.");
    }

    public Element get(int index) {
        throw new UnsupportedOperationException("Nu conține elemente.");
    }
}