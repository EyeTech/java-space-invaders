import java.util.Objects;

import javax.swing.ImageIcon;

public class Won extends Sprite {

    private static final String WON_IMAGE = "/images/won.jpg";

    public Won() {

        setImage(new ImageIcon(Objects.requireNonNull(this.getClass().getResource(WON_IMAGE))).getImage());
        setX(0);
        setY(0);
    }

}
