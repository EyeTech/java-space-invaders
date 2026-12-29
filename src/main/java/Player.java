import java.awt.Image;
import java.awt.event.KeyEvent;
import java.util.Objects;

import javax.swing.ImageIcon;

public class Player extends Sprite {

	private static final int START_Y = 400;
	private static final int START_X = 270;

	private static final String CRAFT_IMAGE = "/images/craft.png";
	private final int width;

	public Player() {
		Image image = new ImageIcon(Objects.requireNonNull(this.getClass().getResource(CRAFT_IMAGE))).getImage();

		width = image.getWidth(null);

		setImage(image);
		setX(START_X);
		setY(START_Y);
	}

	public void act() {
		x += dx;
		if (x <= 2)
			x = 2;
		if (x >= Commons.BOARD_WIDTH - 2 * width)
			x = Commons.BOARD_WIDTH - 2 * width;
	}

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();

		if (key == KeyEvent.VK_LEFT) {
			dx = -2;
		}

		if (key == KeyEvent.VK_RIGHT) {
			dx = 2;
		}

	}

	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();

		if (key == KeyEvent.VK_LEFT) {
			dx = 0;
		}

		if (key == KeyEvent.VK_RIGHT) {
			dx = 0;
		}
	}
}