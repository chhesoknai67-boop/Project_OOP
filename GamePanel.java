import javax.swing.JPanel;
import javax.swing.Renderer;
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
    private final World world = new World();
    private final Camera camera = new Camera();
    private final Renderer renderer = new Renderer(camera);
    private final Hud hud = new Hud();
    private final List<GameObject> drawList = new ArrayList<>();
    private final Set<Integer> down = new HashSet<>();
    private final Random rnd = new Random();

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
            case PLAYING:
                switch (k) {
                    case KeyEvent.VK_LEFT:  case KeyEvent.VK_A: p.moveLeft(); break;
                    case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: p.moveRight(); break;
                    case KeyEvent.VK_UP: case KeyEvent.VK_W: case KeyEvent.VK_SPACE: p.jump(); break;
                    case KeyEvent.VK_DOWN: case KeyEvent.VK_S: p.slide(); break;
                    case KeyEvent.VK_P: case KeyEvent.VK_ESCAPE: state = GameState.PAUSED; break;
                    default: break;
                }
                break;
        }
    }
}