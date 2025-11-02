import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Logic implements ActionListener, KeyListener {
    int frameWidth = 360;
    int frameHeight = 640;

    double velocityX = 0;
    double acceleration = 0.5;
    double friction = 0.90;

    int playerStartPosX = frameWidth / 2;
    int playerStartPosY = frameHeight / 2;
    int playerWidth = 34;
    int playerHeight = 24;

    int pipeStartPosX = frameWidth;
    int pipeStartPosY = 0;
    int pipeWidth = 64;
    int pipeHeight = 512;

    View view;
    JFrame frame;
    Image birdImage;
    Player player;
    Image lowerPipeImage;
    Image upperPipeImage;
    ArrayList<Pipe> pipes;

    Timer gameLoop;
    Timer pipesCooldown;

    double gravity = 0.4;
    int pipeVelocityX = -2;
    int groundLevel = frameHeight - 100; // batas tanah

    boolean downPressed, leftPressed, rightPressed;
    boolean gameOver = false;
    int score = 0;
    JLabel scoreLabel;

    public Logic(JFrame frame) {
        this.frame = frame;

        birdImage = new ImageIcon(getClass().getResource("assets/bird.png")).getImage();
        player = new Player(playerStartPosX, playerStartPosY, playerWidth, playerHeight, birdImage);

        lowerPipeImage = new ImageIcon(getClass().getResource("assets/lowerPipe.png")).getImage();
        upperPipeImage = new ImageIcon(getClass().getResource("assets/upperPipe.png")).getImage();

        pipes = new ArrayList<>();

        pipesCooldown = new Timer(1500, e -> placePipes());
        pipesCooldown.start();

        gameLoop = new Timer(1000 / 60, this);
        gameLoop.start();
    }

    public void setView(View view) {
        this.view = view;
        this.view.addKeyListener(this);
        this.view.setFocusable(true);
        this.view.requestFocusInWindow();
    }

    public Player getPlayer() { return player; }
    public ArrayList<Pipe> getPipes() { return pipes; }

    public void placePipes() {
        int randomPosY = (int) (pipeStartPosY - pipeHeight / 4 - Math.random() * (pipeHeight / 2));
        int openingSpace = frameHeight / 4;

        Pipe upperPipe = new Pipe(pipeStartPosX, randomPosY, pipeWidth, pipeHeight, upperPipeImage);
        pipes.add(upperPipe);

        Pipe lowerPipe = new Pipe(pipeStartPosX, randomPosY + openingSpace + pipeHeight, pipeWidth, pipeHeight, lowerPipeImage);
        pipes.add(lowerPipe);
    }

    public void move() {
        player.setVelocityY(player.getVelocityY() + gravity);

        if (downPressed) player.setVelocityY(4);
        if (leftPressed) velocityX -= acceleration;
        if (rightPressed) velocityX += acceleration;

        velocityX *= friction;

        player.setPosX(player.getPosX() + velocityX);
        player.setPosY(player.getPosY() + player.getVelocityY());
        player.setPosY(Math.max(player.getPosY(), 0));

        if (player.getPosX() < 0) player.setPosX(0);
        if (player.getPosX() > frameWidth - player.getWidth())
            player.setPosX(frameWidth - player.getWidth());

        for (Pipe pipe : pipes) {
            pipe.setPosX(pipe.getPosX() + pipeVelocityX);
        }

        pipes.removeIf(pipe -> pipe.getPosX() + pipe.getWidth() < 0);

        for (int i = 0; i < pipes.size(); i += 2) {
            if (i + 1 >= pipes.size()) break;
            Pipe upper = pipes.get(i);
            Pipe lower = pipes.get(i + 1);
            if (!upper.getpassed() && player.getPosX() > upper.getPosX() + upper.getWidth()) {
                upper.setPassed(true);
                lower.setPassed(true);
                score++;
                updateScoreLabel();
            }
        }
    }

    public void checkCollision() {
        Rectangle playerRect = new Rectangle((int) player.getPosX(), (int) player.getPosY(),
                player.getWidth(), player.getHeight());

        for (Pipe pipe : pipes) {
            Rectangle pipeRect = new Rectangle((int) pipe.getPosX(), (int) pipe.getPosY(),
                    pipe.getWidth(), pipe.getHeight());
            if (playerRect.intersects(pipeRect)) {
                gameOver = true;
                gameLoop.stop();
                pipesCooldown.stop();
                return;
            }
        }

        if (player.getPosY() + player.getHeight() >= groundLevel) {
            player.setPosY(groundLevel - player.getHeight());
            player.setVelocityY(0);
            gameOver = true;
            gameLoop.stop();
            pipesCooldown.stop();
        }
    }

    public void restartGame() {
        pipesCooldown.stop();
        gameLoop.stop();

        player.setPosX(playerStartPosX);
        player.setPosY(playerStartPosY);
        player.setVelocityY(0);
        velocityX = 0;

        gameOver = false;
        score = 0;
        updateScoreLabel();

        pipes.clear();

        gameLoop.start();
        pipesCooldown.start();
        if (view != null) view.repaint();

        for (Pipe pipe : pipes) pipe.setPassed(false);
    }

    // fungsi kembali ke menu
    public void backToMenu() {
        gameLoop.stop();
        pipesCooldown.stop();
        frame.dispose();
        new MainMenu();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            move();
            checkCollision();
            if (view != null) view.repaint();
        } else if (view != null) {
            view.repaint();
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_DOWN) downPressed = false;
        if (key == KeyEvent.VK_LEFT) leftPressed = false;
        if (key == KeyEvent.VK_RIGHT) rightPressed = false;
    }

    @Override public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_SPACE) player.jump();
        if (key == KeyEvent.VK_DOWN) downPressed = true;
        if (key == KeyEvent.VK_LEFT) leftPressed = true;
        if (key == KeyEvent.VK_RIGHT) rightPressed = true;
        if (key == KeyEvent.VK_R && gameOver) restartGame();
    }

    public void setScoreLabel(JLabel label) {
        this.scoreLabel = label;
        updateScoreLabel();
    }

    public void updateScoreLabel() {
        if (scoreLabel != null) scoreLabel.setText("Score: " + score);
    }

    public boolean isGameOver() { return gameOver; }
}
