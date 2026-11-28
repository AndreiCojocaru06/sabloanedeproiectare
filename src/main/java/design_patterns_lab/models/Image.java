package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;
import java.util.concurrent.TimeUnit;

public class Image extends Element {
    private final String url;

    public Image(String url) {
        this.url = url;
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String getUrl() {
        return url;
    }

    @Override
    public void print() {
        System.out.println("Image with name: " + url);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitImage(this);
    }
}