import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class BattleRoyale extends JPanel implements ActionListener, KeyListener {

    int playerX = 380, playerY = 280;
    int health = 100;
    int score = 0;

    boolean up, down, left, right;
    boolean gameOver = false;

    ArrayList<Rectangle> enemies = new ArrayList<>();
    ArrayList<Rectangle> bullets = new ArrayList<>();

    Timer timer;
    Random random = new Random();

    public BattleRoyale() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(new Color(60, 150, 70));

        setFocusable(true);
        addKeyListener(this);

        startGame();

        timer = new Timer(30, this);
        timer.start();
    }

    void startGame() {
        playerX = 380;
        playerY = 280;
        health = 100;
        score = 0;
        gameOver = false;

        enemies.clear();
        bullets.clear();

        for (int i = 0; i < 8; i++) {
            int x = random.nextInt(760);
            int y = random.nextInt(560);
            enemies.add(new Rectangle(x, y, 30, 30));
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLUE);
        g.fillRect(playerX, playerY, 30, 30);

        g.setColor(Color.RED);
        for (Rectangle enemy : enemies) {
            g.fillRect(enemy.x, enemy.y, 30, 30);
        }

        g.setColor(Color.YELLOW);
        for (Rectangle bullet : bullets) {
            g.fillOval(bullet.x, bullet.y, 10, 10);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));

        g.drawString("Health: " + health, 20, 30);
        g.drawString("Kills: " + score, 20, 60);
        g.drawString("Enemies: " + enemies.size(), 620, 30);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));

            if (health <= 0) {
                g.setColor(Color.RED);
                g.drawString("GAME OVER", 280, 280);
            } else {
                g.setColor(Color.YELLOW);
                g.drawString("VICTORY!", 300, 280);
            }

            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press R to Restart", 300, 330);
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            if (up) playerY -= 5;
            if (down) playerY += 5;
            if (left) playerX -= 5;
            if (right) playerX += 5;

            playerX = Math.max(0, Math.min(770, playerX));
            playerY = Math.max(0, Math.min(570, playerY));

            for (Rectangle bullet : new ArrayList<>(bullets)) {
                bullet.y -= 10;

                if (bullet.y < 0) {
                    bullets.remove(bullet);
                    continue;
                }

                for (Rectangle enemy : new ArrayList<>(enemies)) {
                    if (bullet.intersects(enemy)) {
                        enemies.remove(enemy);
                        bullets.remove(bullet);
                        score++;
                        break;
                    }
                }
            }

            Rectangle player = new Rectangle(playerX, playerY, 30, 30);

            for (Rectangle enemy : enemies) {

                if (enemy.x < playerX) enemy.x++;
                if (enemy.x > playerX) enemy.x--;
                if (enemy.y < playerY) enemy.y++;
                if (enemy.y > playerY) enemy.y--;

                if (enemy.intersects(player)) {
                    health--;
                }
            }

            if (health <= 0) {
                health = 0;
                gameOver = true;
            }

            if (enemies.isEmpty()) {
                gameOver = true;
            }
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_W) up = true;
        if (key == KeyEvent.VK_S) down = true;
        if (key == KeyEvent.VK_A) left = true;
        if (key == KeyEvent.VK_D) right = true;

        if (key == KeyEvent.VK_SPACE && !gameOver) {
            bullets.add(new Rectangle(playerX + 10, playerY, 10, 10));
        }

        if (key == KeyEvent.VK_R && gameOver) {
            startGame();
        }
    }

    public void keyReleased(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_W) up = false;
        if (key == KeyEvent.VK_S) down = false;
        if (key == KeyEvent.VK_A) left = false;
        if (key == KeyEvent.VK_D) right = false;
    }

    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Java Battle Royale");

        frame.add(new BattleRoyale());

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}