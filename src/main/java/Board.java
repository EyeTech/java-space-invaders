import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.ResourceBundle;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Board extends JPanel implements Runnable {

    @Serial
	private static final long serialVersionUID = 1L;

	private List<Alien> aliens;
	private Player player;
	private Shot shot;
    private final ResourceBundle resourceBundle;

	private static final int ALIEN_X = 150;
	private static final int ALIEN_Y = 25;
	private int direction = -1;
	private int deaths = 0;

	private boolean inGame = true;
	private boolean haveWon = true;
	private static final String EXPLOSION_IMAGE = "/images/explosion.png";
	private static final String ALIEN_IMAGE = "/images/alien.png";
	private String message;

	private Thread animator;

	public Board(ResourceBundle bundle) {
		resourceBundle = bundle;
        message = resourceBundle.getString("loser.text");

        addKeyListener(new TAdapter());
		setFocusable(true);
		setBackground(Color.black);

		setDoubleBuffered(true);
	}

	public void addNotify() {
		super.addNotify();
		gameInit();
	}

	public void gameInit() {
        Image alienImage = new ImageIcon(Objects.requireNonNull(this.getClass().getResource(ALIEN_IMAGE))).getImage();

        aliens = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 6; j++) {
				Alien alien = new Alien(ALIEN_X + 18 * j, ALIEN_Y + 18 * i);
				alien.setImage(alienImage);
				aliens.add(alien);
			}
		}

		player = new Player();
		shot = new Shot();

		if (animator == null || !inGame) {
			animator = new Thread(this);
			animator.start();
		}
	}

	public void drawAliens(Graphics graphics) {

        for (Alien alien : aliens) {
            if (alien.isVisible()) {
                graphics.drawImage(alien.getImage(), alien.getX(), alien.getY(), this);
            }

            if (alien.isDying()) {
                alien.die();
            }
        }
	}

	public void drawPlayer(Graphics graphics) {
		if (player.isVisible()) {
			graphics.drawImage(player.getImage(), player.getX(), player.getY(), this);
		}

		if (player.isDying()) {
			player.die();
			haveWon = false;
			inGame = false;
		}
	}

	public void drawShot(Graphics graphics) {
		if (shot.isVisible())
			graphics.drawImage(shot.getImage(), shot.getX(), shot.getY(), this);
	}

	public void drawBombing(Graphics graphics) {

        for (Alien alien : aliens) {
            Bomb bomb = alien.getBomb();

            if (!bomb.isDestroyed()) {
                graphics.drawImage(bomb.getImage(), bomb.getX(), bomb.getY(), this);
            }
        }

	}

	public void paint(Graphics graphics) {
		super.paint(graphics);

		graphics.setColor(Color.black);
		graphics.fillRect(0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
		graphics.setColor(Color.green);

		if (inGame) {
			graphics.drawLine(0, Commons.GROUND, Commons.BOARD_WIDTH, Commons.GROUND);
			drawAliens(graphics);
			drawPlayer(graphics);
			drawShot(graphics);
			drawBombing(graphics);
		}

		Toolkit.getDefaultToolkit().sync();
		graphics.dispose();
	}

	public void gameOver() {
		Graphics graphics = this.getGraphics();

		GameOver gameOver = new GameOver();
		Won won = new Won();

		// graphics.setColor(Color.black);
		graphics.fillRect(0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
		if (haveWon) {
			graphics.drawImage(won.getImage(), 0, 0, this);
		} else {
			graphics.drawImage(gameOver.getImage(), 0, 0, this);
		}

        graphics.setColor(new Color(0, 32, 48));
		graphics.fillRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);
		graphics.setColor(Color.white);
		graphics.drawRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);

		Font fontSize14 = new Font("Helvetica", Font.BOLD, 14);
		FontMetrics fontMetrics = this.getFontMetrics(fontSize14);

		graphics.setColor(Color.white);
		graphics.setFont(fontSize14);
		graphics.drawString(message,
                (Commons.BOARD_WIDTH - fontMetrics.stringWidth(message)) / 2,
                Commons.BOARD_WIDTH / 2);
	}

	public void animationCycle() {
		if (deaths == Commons.NUMBER_OF_ALIENS_TO_DESTROY) {
			inGame = false;
			message = resourceBundle.getString("winner.text");
		}

		player.act();
        Image explosionImage = new ImageIcon(Objects.requireNonNull(this.getClass().getResource(EXPLOSION_IMAGE))).getImage();
		// shot
		if (shot.isVisible()) {
			int shotX = shot.getX();
            int shotY = shot.getY();

            for (Alien alien : aliens) {
				int alienX = alien.getX();
				int alienY = alien.getY();

				if (alien.isVisible() && shot.isVisible()) {
					if (shotX >= (alienX) && shotX <= (alienX + Commons.ALIEN_WIDTH)
							&& shotY >= (alienY)
							&& shotY <= (alienY + Commons.ALIEN_HEIGHT)) {
						alien.setImage(explosionImage);
						alien.setDying(true);
						deaths++;
						shot.die();
					}
				}
			}

			int y = shot.getY();
			y -= 8;
			if (y < 0)
				shot.die();
			else
				shot.setY(y);
		}

		// aliens
		for (Alien alien : aliens) {
			int alienX = alien.getX();

            // TODO - alien should know direction of travel, add to Alien class
            // check proximity to RH border
            // if close to border and not moving away from the border, move down
            // -1 moving towards left border
			if (alienX >= Commons.BOARD_WIDTH - Commons.BORDER_RIGHT && direction != -1) {
				direction = -1;
				for (Alien alienRHBorder : aliens) {
                    alienRHBorder.setY(alienRHBorder.getY() + Commons.GO_DOWN);
				}
			}

            // check proximity to LH border
            // if close to border and not moving away from the border, move down
            // 1 moving towards right border
			if (alienX <= Commons.BORDER_LEFT && direction != 1) {
				direction = 1;
                for (Alien alienLHBorder : aliens) {
                    alienLHBorder.setY(alienLHBorder.getY() + Commons.GO_DOWN);
				}
			}
		}

		for (Alien alien : aliens) {
			if (alien.isVisible()) {
				int alienY = alien.getY();
				if (alienY > Commons.GROUND - Commons.ALIEN_HEIGHT) {
					haveWon = false;
					inGame = false;
					message = resourceBundle.getString("aliens.invading");
				}
				alien.act(direction);
			}
		}

		// bombs
		Random generator = new Random();
		for (Alien alien : aliens) {
			int shot = generator.nextInt(15);
			Bomb bomb = alien.getBomb();
			if (shot == Commons.CHANCE && alien.isVisible() && bomb.isDestroyed()) {

				bomb.setDestroyed(false);
				bomb.setX(alien.getX());
				bomb.setY(alien.getY());
			}

			int bombX = bomb.getX();
			int bombY = bomb.getY();
			int playerX = player.getX();
			int playerY = player.getY();

			if (player.isVisible() && !bomb.isDestroyed()) {
				if (bombX >= (playerX) && bombX <= (playerX + Commons.PLAYER_WIDTH)
						&& bombY >= (playerY)
						&& bombY <= (playerY + Commons.PLAYER_HEIGHT)) {
					player.setImage(explosionImage);
					player.setDying(true);
					bomb.setDestroyed(true);
				}
			}

			if (!bomb.isDestroyed()) {
				bomb.setY(bomb.getY() + 1);
				if (bomb.getY() >= Commons.GROUND - Commons.BOMB_HEIGHT) {
					bomb.setDestroyed(true);
				}
			}
		}
	}

	public void run() {
		long beforeTime, timeDiff, sleep;

		beforeTime = System.currentTimeMillis();

		while (inGame) {
			repaint();
			animationCycle();

			timeDiff = System.currentTimeMillis() - beforeTime;
			sleep = Commons.DELAY - timeDiff;

			if (sleep < 0)
				sleep = 1;
			try {
				Thread.sleep(sleep);
			} catch (InterruptedException e) {
				System.out.println("interrupted");
			}
			beforeTime = System.currentTimeMillis();
		}
		gameOver();
	}

	private class TAdapter extends KeyAdapter {

		public void keyReleased(KeyEvent keyEvent) {
			player.keyReleased(keyEvent);
		}

		public void keyPressed(KeyEvent keyEvent) {

			player.keyPressed(keyEvent);
			if (inGame) {
				if (keyEvent.getKeyCode() == KeyEvent.VK_SPACE) {
					if (!shot.isVisible())
						shot = new Shot(player.getX(), player.getY());
				}
			}
		}
	}
}