import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GamePanel extends JPanel {
   

    private GameState state = GameState.MENU;
    private int best;
    private double time;
    private long last = System.nanoTime();

    public GamePanel() {
        setPreferredSize(new Dimension(1280, 720));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (down.add(e.getKeyCode())) onKey(e.getKeyCode());
            }
            @Override public void keyReleased(KeyEvent e) { down.remove(e.getKeyCode()); }
        });
        new Timer(16, e -> tick()).start();
    }

    private void startGame() {
        world.reset(false);
        state = GameState.PLAYING;
    }

    private void onKey(int k) {
        Player p = world.getPlayer();
        switch (state) {
            case MENU:
                if (k == KeyEvent.VK_ENTER || k == KeyEvent.VK_SPACE) startGame();
                break;
            case GAME_OVER:
                if (k == KeyEvent.VK_ENTER || k == KeyEvent.VK_SPACE) startGame();
                break;
            case PAUSED:
                if (k == KeyEvent.VK_P || k == KeyEvent.VK_ESCAPE || k == KeyEvent.VK_ENTER)
                    state = GameState.PLAYING;
                break;
            
        }
    }

    
    }

    private void hints(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    }

    @Override protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        int w = getWidth(), h = getHeight();

       
        hg.dispose();
        Toolkit.getDefaultToolkit().sync();
    }
}
