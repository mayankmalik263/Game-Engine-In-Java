package jade;

import jade.scenes.LevelEditorScene;
import jade.scenes.LevelScene;
import jade.scenes.Scene;
import util.Settings;
import util.Time;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.RenderingHints;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Window {
    private static final Window INSTANCE = new Window();
    private Scene currentScene;
    private boolean running;
    private JFrame frame;
    private GamePanel gamePanel;
    private int frameCounter;

    private Window() {
    }

    public static Window get() {
        return INSTANCE;
    }

    public void run() {
        if (running) {
            return;
        }
        initWindow();
        changeScene(0);
        running = true;
        loop();
    }

    public static void changeScene(int scene) {
        if (scene == 0) {
            INSTANCE.currentScene = new LevelEditorScene();
        } else {
            INSTANCE.currentScene = new LevelScene();
        }
        INSTANCE.currentScene.init();
        INSTANCE.currentScene.start();
    }

    private void loop() {
        while (running) {
            Time.beginFrame();
            currentScene.update(Time.deltaTime());
            MouseListener.get().endFrame();
            frameCounter++;
            gamePanel.repaint();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
        if (frame != null) {
            frame.dispose();
        }
        running = false;
    }

    public Scene getCurrentScene() {
        return currentScene;
    }

    public void stop() {
        running = false;
    }

    private void initWindow() {
        if (frame != null) {
            return;
        }

        try {
            SwingUtilities.invokeAndWait(() -> {
                frame = new JFrame(Settings.WINDOW_TITLE);
                gamePanel = new GamePanel();
                gamePanel.setPreferredSize(new Dimension(Settings.WINDOW_WIDTH, Settings.WINDOW_HEIGHT));
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        running = false;
                    }
                });
                frame.setContentPane(gamePanel);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setResizable(false);
                frame.setVisible(true);
            });
        } catch (Exception e) {
            throw new IllegalStateException("Failed to initialize application window", e);
        }
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            var g2d = (java.awt.Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            g2d.setColor(new Color(28, 31, 46));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            g2d.setColor(new Color(97, 228, 115));
            g2d.setFont(new Font("Consolas", Font.BOLD, 28));
            g2d.drawString("Jade 2D Engine", 36, 54);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Consolas", Font.PLAIN, 18));
            String sceneName = currentScene == null ? "None" : currentScene.getClass().getSimpleName();
            int objectCount = currentScene == null ? 0 : currentScene.getGameObjects().size();
            g2d.drawString("Scene: " + sceneName, 36, 96);
            g2d.drawString("GameObjects: " + objectCount, 36, 126);
            g2d.drawString("Frames: " + frameCounter, 36, 156);
            g2d.drawString("Close the window to stop.", 36, 186);
        }
    }
}

