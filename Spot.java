import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

import java.io.File;

public class Spot extends Circle {

    private boolean clicked;

    public Spot(String imagePath) {

        super(30);

        try {
            Image image = new Image(new File(imagePath).toURI().toString());
        }
        catch (Exception e) {

            System.out.println(
                    "Image loading error"
            );
        }

        clicked = false;
    }

    public boolean isClicked() {

        return clicked;
    }

    public void setClicked(boolean clicked) {

        this.clicked = clicked;
    }
}