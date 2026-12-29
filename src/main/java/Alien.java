import javax.swing.ImageIcon;
import java.util.Objects;

public class Alien extends Sprite {

    private final Bomb bomb;
    private static final String ALIEN_IMAGE = "/images/alien.png";

    public Alien(int x, int y) {

        this.x = x;
        this.y = y;

        bomb = new Bomb(x, y);
        setImage(new ImageIcon(Objects.requireNonNull(this.getClass().getResource(ALIEN_IMAGE))).getImage());

    }

    public void act(int direction) {
        this.x += direction;
    }

 	public Bomb getBomb() {
		return bomb;
	}

}