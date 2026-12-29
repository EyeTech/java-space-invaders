import javax.swing.ImageIcon;
import java.util.Objects;

public class Bomb extends Sprite {

	private static final String IMAGE_LOCATION = "/images/bomb.png";
	private boolean destroyed;

	public Bomb(int x, int y) {

        setDestroyed(true);
		this.x = x;
		this.y = y;
		setImage(new ImageIcon(Objects.requireNonNull(this.getClass().getResource(IMAGE_LOCATION))).getImage());
	}

	public void setDestroyed(boolean destroyed) {
		this.destroyed = destroyed;
	}

	public boolean isDestroyed() {
		return destroyed;
	}
}
