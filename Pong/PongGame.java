import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PongGame extends JPanel implements Runnable {
    static final int WIDTH = 1000, HEIGHT = 600;
    Thread gameThread;
    Ball ball;
    Paddle paddle1, paddle2;
    int score1 = 0, score2 = 0;

    public PongGame() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(new Color(44, 62, 80)); // Cor Midnight Blue
        this.setFocusable(true);
        this.addKeyListener(new AL());
        
        resetGame();
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void resetGame() {
        ball = new Ball(WIDTH/2 - 10, HEIGHT/2 - 10, 20, 20);
        paddle1 = new Paddle(20, HEIGHT/2 - 50, 15, 100, 1);
        paddle2 = new Paddle(WIDTH - 35, HEIGHT/2 - 50, 15, 100, 2);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        draw(g2d);
    }

    public void draw(Graphics g) {
        // Linha central
        g.setColor(new Color(255, 255, 255, 50));
        g.drawLine(WIDTH/2, 0, WIDTH/2, HEIGHT);
        
        // Placar
        g.setFont(new Font("Consolas", Font.BOLD, 60));
        g.drawString(String.valueOf(score1), WIDTH/2 - 80, 50);
        g.drawString(String.valueOf(score2), WIDTH/2 + 50, 50);

        ball.draw(g);
        paddle1.draw(g);
        paddle2.draw(g);
    }

    public void move() {
        ball.update();
        paddle1.update();
        paddle2.update();
    }

    public void checkCollision() {
        // Bola bate no topo/fundo
        if (ball.y <= 0 || ball.y >= HEIGHT - ball.height) ball.yVelocity *= -1;

        // Bola bate nas raquetes
        if (ball.getBounds().intersects(new Rectangle(paddle1.x, paddle1.y, paddle1.width, paddle1.height))) {
            ball.xVelocity = Math.abs(ball.xVelocity) + 1; // Aumenta velocidade
        }
        if (ball.getBounds().intersects(new Rectangle(paddle2.x, paddle2.y, paddle2.width, paddle2.height))) {
            ball.xVelocity = -Math.abs(ball.xVelocity) - 1;
        }

        // Sistema de Pontos
        if (ball.x <= 0) { score2++; resetGame(); }
        if (ball.x >= WIDTH) { score1++; resetGame(); }
    }

    public void run() {
        while (true) {
            move();
            checkCollision();
            repaint();
            try { Thread.sleep(10); } catch (Exception e) {}
        }
    }

    // Listener de Teclado Interno
    public class AL extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_W) paddle1.setYDirection(-1);
            if (e.getKeyCode() == KeyEvent.VK_S) paddle1.setYDirection(1);
            if (e.getKeyCode() == KeyEvent.VK_UP) paddle2.setYDirection(-1);
            if (e.getKeyCode() == KeyEvent.VK_DOWN) paddle2.setYDirection(1);
        }
        public void keyReleased(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_S) paddle1.setYDirection(0);
            if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_DOWN) paddle2.setYDirection(0);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Modern Pong - Java Edition");
        PongGame game = new PongGame();
        frame.add(game);
        frame.setResizable(false);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}