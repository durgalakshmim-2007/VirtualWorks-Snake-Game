
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {

    private final int WIDTH = 600;
    private final int HEIGHT = 600;
    private final int SIZE = 25;
    private final int TOTAL = (WIDTH * HEIGHT) / (SIZE * SIZE);

    private final int[] snakeX = new int[TOTAL];
    private final int[] snakeY = new int[TOTAL];

    private int bodyParts = 3;
    private int foodX;
    private int foodY;
    private int score = 0;

    private char direction = 'R';
    private boolean running = false;

    private Timer timer;
    private Random random;

    public SnakeGame() {
        random = new Random();

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        if (direction != 'R') direction = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (direction != 'L') direction = 'R';
                        break;
                    case KeyEvent.VK_UP:
                        if (direction != 'D') direction = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        if (direction != 'U') direction = 'D';
                        break;
                }
            }
        });

        startGame();
    }

    public void startGame() {
        newFood();
        running = true;
        timer = new Timer(120, this);
        timer.start();
    }

    public void newFood() {
        foodX = random.nextInt(WIDTH / SIZE) * SIZE;
        foodY = random.nextInt(HEIGHT / SIZE) * SIZE;
    }

    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        switch (direction) {
            case 'U': snakeY[0] -= SIZE; break;
            case 'D': snakeY[0] += SIZE; break;
            case 'L': snakeX[0] -= SIZE; break;
            case 'R': snakeX[0] += SIZE; break;
        }
    }

    public void checkFood() {
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            bodyParts++;
            score++;
            newFood();
        }
    }

    public void checkCollision() {
        for (int i = bodyParts; i > 0; i--) {
            if (snakeX[0] == snakeX[i] &&
                snakeY[0] == snakeY[i]) {
                running = false;
            }
        }

        if (snakeX[0] < 0 || snakeX[0] >= WIDTH ||
            snakeY[0] < 0 || snakeY[0] >= HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
            checkCollision();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (running) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, SIZE, SIZE);

            for (int i = 0; i < bodyParts; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(Color.YELLOW);
                }

                g.fillRect(snakeX[i], snakeY[i], SIZE, SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Score: " + score, 10, 25);

        } else {
            gameOver(g);
        }
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());

        String message = "Game Over";
        g.drawString(message,
                (WIDTH - metrics.stringWidth(message)) / 2,
                HEIGHT / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Final Score: " + score,
                WIDTH / 2 - 70, HEIGHT / 2 + 40);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");

        SnakeGame game = new SnakeGame();

        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
