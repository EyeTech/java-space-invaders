import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.io.Serial;
import java.util.Locale;
import java.util.ResourceBundle;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class SpaceInvaders extends JFrame {

	@Serial
    private static final long serialVersionUID = -4905230094675077405L;
    private final ResourceBundle bundle;

    // Initialise to default locale
    private String language = "pt";
    private String country = "BR";

	JFrame gameFrame = new JFrame();
	JFrame initialFrame = new JFrame();
	JFrame helpFrame = new JFrame();

	public SpaceInvaders(String[] args) {
        processArgs(args);
        bundle = getResourceBundle(getLanguage(), getCountry());

        String initialHeader = "<html><br><br>" + bundle.getString("initial.header") + "</html>";
        JLabel initialHeaderLabel = new JLabel(initialHeader, SwingConstants.CENTER);
        initialHeaderLabel.setFont(new Font("Helvetica", Font.BOLD, 20));

        String initialText = "<html>" + bundle.getString("initial.text") + "</html>";
        JLabel initialTextLabel  = new JLabel(initialText, SwingConstants.CENTER);
        initialTextLabel.setFont(new Font("Helvetica", Font.BOLD, 12));

        JButton startButton = new JButton(bundle.getString("start.mission.button"));
        startButton.addActionListener(new ButtonListener());
        startButton.setBounds(800, 800, 200, 100);

        JButton helpButton = new JButton(bundle.getString("help.button"));
        helpButton.addActionListener(new HelpButton());

		initialFrame.setTitle(bundle.getString("initial.title"));
		initialFrame.add(initialTextLabel);
		initialFrame.add(initialHeaderLabel, BorderLayout.PAGE_START);

		JPanel lowerPanel = new JPanel();
        lowerPanel.add(startButton);
        lowerPanel.add(helpButton);

		initialFrame.add(lowerPanel, BorderLayout.PAGE_END);
		initialFrame.setSize(500, 500);
		initialFrame.setLocationRelativeTo(null);
		initialFrame.setVisible(true);
		initialFrame.setResizable(false);

	}

	public void closeIntro() {
		initialFrame.dispose();
		helpFrame.dispose();
	}

	public void closeHelp() {
		helpFrame.dispose();
	}

	static void main(String[] args) {
		new SpaceInvaders(args);
	}

    private ResourceBundle getResourceBundle(String language, String country) {
        // Options, pt-BR or en-GB
        return ResourceBundle.getBundle("Game_Text", Locale.of(language, country));
    }

    private class ButtonListener implements ActionListener {

		public void actionPerformed(ActionEvent event) {

            gameFrame.setTitle(bundle.getString("game.title"));
			gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			gameFrame.setSize(Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
			gameFrame.getContentPane().add(new Board(bundle));
			gameFrame.setResizable(false);
			gameFrame.setLocationRelativeTo(null);
			gameFrame.setVisible(true);
			closeIntro();

		}
	}

	private class CloseHelp implements ActionListener {
		public void actionPerformed(ActionEvent event) {
			closeHelp();
		}
	}

	private class HelpButton implements ActionListener {
		public void actionPerformed(ActionEvent event) {
			JButton close = new JButton(bundle.getString("close.button"));
			close.addActionListener(new CloseHelp());

			String helpHeader = "<html><br>" + bundle.getString("help.header") + "</html>";
            JLabel helpHeaderLabel = new JLabel(helpHeader, SwingConstants.CENTER);
            helpHeaderLabel.setFont(new Font("Helvetica", Font.BOLD, 20));

            String helpText = "<html>" + bundle.getString("help.text") + "</html> ";
            JLabel helpTextLabel = new JLabel(helpText, SwingConstants.CENTER);
            helpTextLabel.setFont(new Font("Helvetica", Font.BOLD, 12));

            helpFrame.setTitle(bundle.getString("help.title"));
			helpFrame.add(helpTextLabel);
			helpFrame.add(helpHeaderLabel, BorderLayout.PAGE_START);
			helpFrame.add(close, BorderLayout.PAGE_END);
			helpFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			helpFrame.setSize(250, 290);
			helpFrame.setResizable(false);
			helpFrame.setLocationRelativeTo(null);
			helpFrame.setVisible(true);
		}
	}

    private void processArgs(String[] args) {
        if (args.length != 0) {
            String[] components = args[0].split("_", 2);
            if (components.length == 2) {
                setLanguage(components[0]);
                setCountry(components[1]);
            }
        }
    }

    private String getLanguage() {return language;}
    private void setLanguage(String language) {this.language = language;}

    private String getCountry() {return country;}
    private void setCountry(String country) {this.country = country;}

}