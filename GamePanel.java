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
    private void tick() {
        long now = System.nanoTime();
        double dt = Math.min(0.05, (now - last) / 1e9);
        last = now;
        time += dt;
       
        }
        repaint();
        @Override protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        int w = getWidth(), h = getHeight();

        Graphics2D g = (Graphics2D) gr.create();
        hints(g);
        renderer.begin(g, world.getPalette(), w, h);
        double sh = world.getShake();
        if (sh > 0) g.translate((rnd.nextDouble() - 0.5) * 26 * sh, (rnd.nextDouble() - 0.5) * 26 * sh);

        renderer.drawBackdrop(camera.getX(), time);
        renderer.drawGround(world.getDistance());

        drawList.clear();
        world.collectRenderables(drawList);
        drawList.sort(Comparator.comparingDouble(GameObject::sortZ).reversed());
        for (GameObject o : drawList) {
            renderer.setHighQuality(o.highQuality());
            o.render(renderer);
        }
}