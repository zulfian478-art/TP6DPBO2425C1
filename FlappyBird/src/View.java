import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class View extends JPanel {
    int width = 360;
    int height = 640;

    private Logic logic;
    private Image background;
    JLabel scoreLabel = new JLabel("Score: 0");
    JButton backToMenuButton;

    public View(Logic logic) {
        this.logic = logic;
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.cyan);

        setFocusable(true);
        addKeyListener(logic);

        setLayout(null);
        scoreLabel.setBounds(10, 10, 200, 30);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel.setForeground(Color.WHITE);
        add(scoreLabel);
        logic.setScoreLabel(scoreLabel);

        // load background
        background = new ImageIcon(getClass().getResource("assets/background.png")).getImage();

        // tombol back ke menu (muncul saat game over)
        backToMenuButton = new JButton("Back to Menu");
        backToMenuButton.setBounds(width / 2 - 80, height / 2 + 80, 160, 40);
        backToMenuButton.setVisible(false);
        backToMenuButton.addActionListener(e -> logic.backToMenu());
        add(backToMenuButton);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // gambar background
        if (background != null) {
            g.drawImage(background, 0, 0, width, height, null);
        }

        // gambar pipa
        ArrayList<Pipe> pipes = logic.getPipes();
        if (pipes != null) {
            for (Pipe pipe : pipes) {
                g.drawImage(pipe.getImage(), (int) pipe.getPosX(), (int) pipe.getPosY(),
                        pipe.getWidth(), pipe.getHeight(), null);
            }
        }

        // gambar burung
        Player player = logic.getPlayer();
        if (player != null) {
            g.drawImage(player.getImage(), (int) player.getPosX(), (int) player.getPosY(),
                    player.getWidth(), player.getHeight(), null);
        }

        // teks Game Over
        if (logic.isGameOver()) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("GAME OVER", width / 2 - 120, height / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press 'R' to Restart", width / 2 - 90, height / 2 + 40);

            backToMenuButton.setVisible(true);
        } else {
            backToMenuButton.setVisible(false);
        }
    }
}
