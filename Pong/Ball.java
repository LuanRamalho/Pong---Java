import java.awt.*;
import java.util.Random;

public class Ball {
    public int x, y, width, height;
    public int xVelocity, yVelocity;
    private int initialSpeed = 4;

    public Ball(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        
        Random random = new Random();
        this.xVelocity = (random.nextBoolean() ? 1 : -1) * initialSpeed;
        this.yVelocity = (random.nextBoolean() ? 1 : -1) * initialSpeed;
    }

    // ADICIONE ESTE MÉTODO AQUI:
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void update() {
        x += xVelocity;
        y += yVelocity;
    }

    public void draw(Graphics g) {
        g.setColor(new Color(236, 240, 241));
        g.fillOval(x, y, width, height);
    }
}