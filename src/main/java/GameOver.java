import java.util.Objects;

import javax.swing.ImageIcon;

public class GameOver extends Sprite {

	private static final String GAME_OVER_IMAGE = "/img/gameover.png";

	public GameOver() {
		setImage(new ImageIcon(Objects.requireNonNull(this.getClass().getResource(GAME_OVER_IMAGE))).getImage());
		setX(0);
		setY(0);
	}

}
