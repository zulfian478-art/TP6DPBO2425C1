import java.awt.*;

public class Player {
    private double posX;
    private double posY;
    private int width;
    private int height;
    private Image image;
    private  double velocityY;
    private int gravity =  1;
    private double velocityX;

    public Player(double posX, double posY, int width, int height, Image image) {
        this.posX = posX;
        this.posY = posY;
        this.height = height;
        this.width = width;
        this.image = image;

        this.velocityY = -0;
    }

    // Getter dan Setter untuk posX
    public double getPosX() {
        return posX;
    }

    public void setPosX(double posX) {
        this.posX = posX;
    }

    // Getter dan Setter untuk posY
    public double getPosY() {
        return posY;
    }

    public void setPosY(double posY) {
        this.posY = posY;
    }

    // Getter dan Setter untuk width
    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    // Getter dan Setter untuk height
    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    // Getter dan Setter untuk image
    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public  double getVelocityY(){
        return velocityY;
    }

    public void setVelocityY( double  velocityY){
        this.velocityY = velocityY;
    }

    // logika update posisi burung
    public void update() {
        velocityY += gravity * 0.2; // gravitasi halus
        posY += velocityY;

        // mencegah burung keluar dari layar atas/bawah
        if (posY < 0) {
            posY = 0;
            velocityY = 0;
        }
    }


    public void jump() {
        velocityY = -7; // nilai negatif untuk ke atas
    }


    public void draw(Graphics g) {
        g.drawImage(image, (int)posX, (int)posY, width, height, null);
    }

    public double getVelocityX() {
        return velocityX;
    }

    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
}
