import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class GameWindow extends JFrame {
    private GameManager manager;
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private boolean isShowingHelp = false;
    private boolean isShowingRecords = false;

    public GameWindow() {
        setTitle("Tetris Race");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        mainPanel.add(new MenuPanel(), "Menu");
        mainPanel.add(new GamePanel(), "Game");

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class MenuPanel extends JPanel {
        private final int B_SIZE = 25;
        private JButton playBtn, recordBtn, exitBtn, helpBtn;

        public MenuPanel() {
            setPreferredSize(new Dimension(800, 600));
            setLayout(null);

            playBtn = createStyledButton("Играть", 300, 250, 200, 70);
            playBtn.addActionListener(e -> {
                manager = new GameManager(GameWindow.this);
                cardLayout.show(mainPanel, "Game");
                mainPanel.getComponent(1).requestFocusInWindow();
            });

            recordBtn = createStyledButton("Рекорды", 325, 340, 150, 45);
            recordBtn.addActionListener(e -> {
                isShowingRecords = true;
                toggleButtons(false);
                repaint();
            });

            exitBtn = createStyledButton("Выход", 325, 400, 150, 45);
            exitBtn.addActionListener(e -> System.exit(0));

            helpBtn = new JButton("?");
            helpBtn.setBounds(20, 520, 50, 50);
            helpBtn.addActionListener(e -> {
                isShowingHelp = true;
                toggleButtons(false);
                repaint();
            });

            add(playBtn); add(recordBtn); add(exitBtn); add(helpBtn);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (isShowingHelp || isShowingRecords) {
                        if (e.getX() > 10 && e.getX() < 70 && e.getY() > 510 && e.getY() < 580) {
                            isShowingHelp = false;
                            isShowingRecords = false;
                            toggleButtons(true);
                            repaint();
                        }
                    }
                }
            });
        }

        private void toggleButtons(boolean visible) {
            playBtn.setVisible(visible);
            recordBtn.setVisible(visible);
            exitBtn.setVisible(visible);
            helpBtn.setVisible(visible);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(new Color(180, 180, 180));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            if (isShowingHelp || isShowingRecords) {
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.15f));
            }
            drawTitle(g2d, 100, 50);

            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

            if (isShowingHelp) drawOverlay(g2d, "HELP");
            if (isShowingRecords) drawOverlay(g2d, "RECORDS");
        }

        private void drawTitle(Graphics g, int x, int y) {
            int[][] T = {{0,0},{1,0},{2,0},{1,1},{1,2},{1,3},{1,4}};
            int[][] E = {{0,0},{0,1},{0,2},{0,3},{0,4},{1,0},{2,0},{1,2},{2,2},{1,4},{2,4}};
            int[][] R = {{0,0},{0,1},{0,2},{0,3},{0,4},{1,0},{2,0},{2,1},{1,2}};
            int[][] I = {{0,0},{0,1},{0,2},{0,3},{0,4},{2,0},{2,1},{2,2},{2,3},{2,4},{1,2}};
            int[][] C = {{0,0},{1,0},{2,0}, {0,1}, {0,2}, {0,3}, {0,4}, {1,4}, {2,4}};

            drawLetter(g, T, x, y, new Color(0, 120, 215));
            drawLetter(g, E, x + 90, y, Color.YELLOW);
            drawLetter(g, T, x + 180, y, new Color(0, 120, 215));
            drawLetter(g, R, x + 270, y, new Color(40, 180, 70));
            drawLetter(g, I, x + 360, y, new Color(160, 40, 160));
            drawLetter(g, C, x + 470, y, new Color(0, 190, 230)); // С стала русской
        }

        private void drawLetter(Graphics g, int[][] blocks, int ox, int oy, Color c) {
            for (int[] b : blocks) {
                g.setColor(c);
                g.fillRect(ox + b[0]*B_SIZE, oy + b[1]*B_SIZE, B_SIZE, B_SIZE);
                g.setColor(new Color(0,0,0,50));
                g.drawRect(ox + b[0]*B_SIZE, oy + b[1]*B_SIZE, B_SIZE, B_SIZE);
            }
        }

        private void drawOverlay(Graphics g, String type) {
            g.setColor(new Color(255, 255, 255, 235));
            g.fillRect(0, 0, 800, 600);

            g.setColor(Color.BLACK);
            if (type.equals("HELP")) {
                g.setFont(new Font("Arial", Font.BOLD, 35));
                g.drawString("ЦЕЛЬ ИГРЫ", 300, 100);
                g.setFont(new Font("Arial", Font.ITALIC, 20));
                g.drawString("Заполняйте линии, чтобы заработать очки.", 200, 150);
                g.drawString("Не дайте фигурам достичь верхнего края!", 205, 180);

                g.setFont(new Font("Arial", Font.BOLD, 28));
                g.drawString("УПРАВЛЕНИЕ", 305, 260);
                g.setFont(new Font("Arial", Font.PLAIN, 22));
                g.drawString("[W] — Поворот", 325, 310);
                g.drawString("[A] [D] — Влево / Вправо", 285, 345);
                g.drawString("[S] — Быстрое падение", 300, 380);

                g.setFont(new Font("Arial", Font.BOLD, 45));
                g.drawString("Удачи!", 330, 520);
            } else {
                g.setFont(new Font("Arial", Font.BOLD, 35));
                g.drawString("ТАБЛИЦА РЕКОРДОВ", 230, 100);
                List<Integer> scores = loadScores();
                g.setFont(new Font("Arial", Font.PLAIN, 24));
                for(int i=0; i<Math.min(5, scores.size()); i++) {
                    g.drawString((i+1) + ". Игрок ........ " + scores.get(i), 290, 200 + i*45);
                }
            }

            g.setColor(new Color(200, 0, 0));
            g.fillOval(15, 515, 50, 50);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("X", 29, 550);
        }
    }

    private class GamePanel extends JPanel {
        private final int TILE = 25;
        public GamePanel() {
            setPreferredSize(new Dimension(800, 600));
            setFocusable(true);
            addKeyListener(new KeyAdapter() {
                @Override public void keyPressed(KeyEvent e) {
                    if (manager != null) manager.handleInput(e.getKeyCode());
                }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(new Color(160, 160, 160));
            g.fillRect(0, 0, 800, 600);
            if (manager == null) return;

            int offsetX = 250, offsetY = 40;

            // Фон стакана
            g.setColor(new Color(50, 50, 50));
            g.fillRect(offsetX, offsetY, 10 * TILE, 20 * TILE);

            // Сетка в стакане
            g.setColor(new Color(60, 60, 60));
            for(int x = 0; x <= 10; x++) g.drawLine(offsetX + x*TILE, offsetY, offsetX + x*TILE, offsetY + 20*TILE);
            for(int y = 0; y <= 20; y++) g.drawLine(offsetX, offsetY + y*TILE, offsetX + 10*TILE, offsetY + y*TILE);

            // Граница стакана
            g.setColor(Color.BLACK);
            g.drawRect(offsetX, offsetY, 10 * TILE, 20 * TILE);

            // Зафиксированные блоки
            int[][] grid = manager.getBoard().getGrid();
            for(int y=0; y<20; y++) {
                for(int x=0; x<10; x++) {
                    if(grid[y][x] != 0) drawBlock(g, x, y, grid[y][x], offsetX, offsetY);
                }
            }
            // Текущая фигура
            Piece p = manager.getCurrentPiece();
            for(Point b : p.getBody()) drawBlock(g, p.position.x + b.x, p.position.y + b.y, p.color, offsetX, offsetY);


            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 28)); // Увеличен шрифт
            g.drawString("Счет : " + manager.getScore(), 540, 70);

            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.drawString("Следующая:", 540, 140);

            Piece next = manager.getNextPiece();
            for(Point b : next.getBody()) drawBlock(g, b.x + 23, b.y + 7, next.color, 0, 0);

            // Управление
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("УПРАВЛЕНИЕ:", 540, 450);
            g.setFont(new Font("Arial", Font.PLAIN, 17));
            g.drawString("A / D  - Влево / Вправо", 540, 485);
            g.drawString("W      - Поворот", 540, 515);
            g.drawString("S      - Ускорить", 540, 545);
        }
        private void drawBlock(Graphics g, int x, int y, int colorIdx, int offX, int offY) {
            Color[] colors = {Color.BLACK, Color.CYAN, Color.BLUE, Color.ORANGE, Color.YELLOW, Color.MAGENTA, Color.GREEN, Color.RED};
            g.setColor(colors[colorIdx]);
            g.fillRect(offX + x*TILE, offY + y*TILE, TILE, TILE);
            g.setColor(new Color(0,0,0,100));
            g.drawRect(offX + x*TILE, offY + y*TILE, TILE, TILE);
        }
    }

    private JButton createStyledButton(String text, int x, int y, int w, int h) {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, h);
        b.setBackground(new Color(45, 45, 45));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 22));
        b.setFocusPainted(false);
        return b;
    }

    private void saveScore(int s) {
        try (PrintWriter out = new PrintWriter(new FileWriter("scores.txt", true))) {
            out.println(s);
        } catch (IOException e) {}
    }

    private List<Integer> loadScores() {
        List<Integer> list = new ArrayList<>();
        try (Scanner sc = new Scanner(new File("scores.txt"))) {
            while(sc.hasNextInt()) list.add(sc.nextInt());
        } catch (Exception e) {}
        Collections.sort(list, Collections.reverseOrder());
        return list;
    }

    public void handleGameOver(int score) {
        saveScore(score);
        JOptionPane.showMessageDialog(this, "Игра окончена!\nРезультат: "+ score);
        cardLayout.show(mainPanel, "Menu");
    }

    public static void main(String[] args) { new GameWindow(); }
}