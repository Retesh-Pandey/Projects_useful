import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class AutumnTrees extends JPanel {

    Random random = new Random();

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Sky
        g.setColor(new Color(255, 220, 170));
        g.fillRect(0, 0, 800, 600);

        // Ground
        g.setColor(new Color(180, 120, 50));
        g.fillRect(0, 450, 800, 150);

        // Draw trees
        drawTree(g, 150, 450);
        drawTree(g, 400, 450);
        drawTree(g, 650, 450);

        // Falling autumn leaves
        Random r = new Random(10);

        for (int i = 0; i < 100; i++) {
            int x = r.nextInt(800);
            int y = r.nextInt(500);

            Color[] colors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                new Color(180, 70, 20)
            };

            g.setColor(colors[r.nextInt(colors.length)]);
            g.fillOval(x, y, 10, 7);
        }
    }

    void drawTree(Graphics g, int x, int y) {

        // Tree trunk
        g.setColor(new Color(100, 50, 20));
        g.fillRect(x - 15, y - 180, 30, 180);

        Color[] colors = {
            Color.RED,
            Color.ORANGE,
            Color.YELLOW,
            new Color(200, 80, 20)
        };

        Random r = new Random(x);

        // Tree leaves
        for (int i = 0; i < 120; i++) {
            int leafX = x - 100 + r.nextInt(200);
            int leafY = y - 300 + r.nextInt(150);

            g.setColor(colors[r.nextInt(colors.length)]);
            g.fillOval(leafX, leafY, 25, 25);
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Beautiful Autumn Trees");

        frame.add(new AutumnTrees());
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}