import java.awt.*;

public class Pipe {
    private double posX;
    private double posY;
    private int width;
    private int height;
    private Image image;
    private  double velocityY;
    boolean passed;
    private boolean scored = false;

    public Pipe(double posX, double posY, int width, int height,Image image){
        this.posX = posX;
        this.posY = posY;
        this.height = height;
        this.width = width;
        this.image = image;

        this.velocityY = 0;
        this.passed = false;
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

    public boolean getpassed(){
        return passed;
    }

    public void setPassed(boolean passed){
        this.passed = passed;
    }



    public boolean isScored() {
        return scored;
    }

    public void setScored(boolean scored) {
        this.scored = scored;
    }


}
