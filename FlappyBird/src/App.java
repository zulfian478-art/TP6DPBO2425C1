import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) {
        new MainMenu();
    }
}

class MainMenu extends JFrame {
    private Image background;
    private Image birdImage;
    private double birdY = 250;
    private double velocity = 0.8;
    private boolean goingUp = true;
    private Timer birdTimer;

    public MainMenu() {
        setTitle("Flappy Bird - Main Menu");
        setSize(360, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Load background & burung
        background = new ImageIcon(getClass().getResource("assets/background.png")).getImage();
        birdImage = new ImageIcon(getClass().getResource("assets/bird.png")).getImage();

        // Panel utama dengan background dan burung
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // gambar background
                g.drawImage(background, 0, 0, getWidth(), getHeight(), null);

                // gambar burung
                g.drawImage(birdImage, getWidth() / 2 - 20, (int) birdY, 40, 30, null);
            }
        };
        panel.setLayout(null);
        add(panel);

        // Label judul
        JLabel title = new JLabel("Flappy Bird", SwingConstants.CENTER);
        title.setFont(new Font("Comic Sans MS", Font.BOLD, 38));
        title.setForeground(Color.YELLOW);
        title.setBounds(30, 100, 300, 60);
        panel.add(title);

        // Tombol Play
        JButton playButton = new JButton("▶ Play Game");
        playButton.setFont(new Font("Arial", Font.BOLD, 20));
        playButton.setBackground(new Color(255, 230, 100));
        playButton.setFocusPainted(false);
        playButton.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3));
        playButton.setBounds(90, 370, 180, 50);
        panel.add(playButton);

        // Tombol Exit
        JButton exitButton = new JButton("✖ Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 20));
        exitButton.setBackground(new Color(255, 150, 150));
        exitButton.setFocusPainted(false);
        exitButton.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        exitButton.setBounds(90, 450, 180, 50);
        panel.add(exitButton);

        // Hover efek
        playButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                playButton.setBackground(new Color(255, 250, 150));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                playButton.setBackground(new Color(255, 230, 100));
            }
        });

        exitButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                exitButton.setBackground(new Color(255, 180, 180));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                exitButton.setBackground(new Color(255, 150, 150));
            }
        });

        // Aksi tombol
        playButton.addActionListener(e -> {
            birdTimer.stop();
            dispose();
            openGame();
        });
        exitButton.addActionListener(e -> System.exit(0));

        // Timer animasi burung
        birdTimer = new Timer(16, e -> {
            if (goingUp) {
                birdY -= velocity;
                if (birdY <= 220) goingUp = false;
            } else {
                birdY += velocity;
                if (birdY >= 260) goingUp = true;
            }
            panel.repaint();
        });
        birdTimer.start();

        setVisible(true);
    }

    private void openGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 640);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        Logic logic = new Logic(frame);
        View view = new View(logic);
        logic.setView(view);

        frame.add(view);
        frame.pack();
        frame.setVisible(true);
        view.requestFocus();
    }
}
