import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.util.Random;

/**
 * Tiny software 3D engine on top of Java2D: perspective projection, near-plane clipping,
 * face lighting, distance fog, glow, shadows and the animated sky / ground.
 */
public class Renderer {
    private static final double FOG_START = 28, FOG_END = 150;
    private static final long AA_AREA_LIMIT = 4000;   // px^2
    private boolean aaOn = true;
    private boolean highQuality = false;   // true = always anti-alias (set per object)

    private final Camera cam;
    private Graphics2D g;
    private Palette pal = Palette.DUSK;
    private int w, h;

    private final double[] tmp = new double[3], tmp2 = new double[3], tmp3 = new double[3];
    private final double[] cxv = new double[8], cyv = new double[8], cdv = new double[8];
    private final double[] oxv = new double[8], oyv = new double[8], odv = new double[8];
    private final int[] sx = new int[8], sy = new int[8];

    private final float[] starX = new float[150], starY = new float[150], starP = new float[150];
    private final int[][] skyline = new int[2][64];

    public Renderer(Camera cam) {
        this.cam = cam;
        Random r = new Random(7);
        for (int i = 0; i < starX.length; i++) {
            starX[i] = r.nextFloat(); starY[i] = r.nextFloat(); starP[i] = r.nextFloat();
        }
        for (int l = 0; l < 2; l++)
            for (int i = 0; i < 64; i++) skyline[l][i] = 20 + r.nextInt(l == 0 ? 70 : 110);
    }

    public void begin(Graphics2D g, Palette pal, int w, int h) {
        this.g = g; this.pal = pal; this.w = w; this.h = h;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        aaOn = true;
        cam.resize(w, h);
    }
}