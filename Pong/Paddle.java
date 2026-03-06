import java.awt.*;

public class Paddle {
    public int x, y, width, height, id;
    public int yVelocity;
    private int speed = 7;

    public Paddle(int x, int y, int width, int height, int id) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.id = id;
    }

    public void update() {
        y += yVelocity;
        // Limites da tela
        if (y <= 0) y = 0;
        if (y >= 600 - height) y = 600 - height;
    }

    public void draw(Graphics g) {
        g.setColor(id == 1 ? new Color(52, 152, 219) : new Color(231, 76, 60)); // Azul vs Vermelho
        g.fillRect(x, y, width, height);
    }

    public void setYDirection(int yDir) {
        yVelocity = yDir * speed;
    }
}