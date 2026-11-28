package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;
import jakarta.persistence.Entity;
import java.util.concurrent.TimeUnit;

@Entity
public class Image extends BaseElement {
    private String url;

    public Image() {
    }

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

    public void setUrl(String url) {
        this.url = url;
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