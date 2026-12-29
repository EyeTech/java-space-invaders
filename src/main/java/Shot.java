import javax.swing.ImageIcon;
import java.util.Objects;


public class Shot extends Sprite {

    private static final String SHOT_IMAGE = "/images/shot.png";
    private static final int H_SPACE = 6;
    private static final int V_SPACE = 1;

    public Shot() {
    }

    public Shot(int x, int y) {

        setImage(new ImageIcon(Objects.requireNonNull(this.getClass().getResource(SHOT_IMAGE))).getImage());
        setX(x + H_SPACE);
        setY(y - V_SPACE);
    }
}