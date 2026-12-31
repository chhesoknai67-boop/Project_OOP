import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.util.Random;

public class Renderer {
    private static final double FOG_START = 28, FOG_END = 150;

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

    private void fillQuad(Color c, boolean fogged, double[] p) {
        double dsum = 0;
        for (int i = 0; i < 4; i++) {
            cam.toCamera(p[i * 3], p[i * 3 + 1], p[i * 3 + 2], tmp);
            cxv[i] = tmp[0]; cyv[i] = tmp[1]; cdv[i] = tmp[2]; dsum += tmp[2];
        }
        int m = clip(4);
        if (m < 3) return;
        double f = cam.getFocal();
        for (int k = 0; k < m; k++) {
            double s = f / odv[k];
            sx[k] = (int) Math.round(cam.getCx() + oxv[k] * s);
            sy[k] = (int) Math.round(cam.getCy() - oyv[k] * s);
        }
        int minX = sx[0], maxX = sx[0], minY = sy[0], maxY = sy[0];
        for (int k = 1; k < m; k++) {
            minX = Math.min(minX, sx[k]); maxX = Math.max(maxX, sx[k]);
            minY = Math.min(minY, sy[k]); maxY = Math.max(maxY, sy[k]);
        }
        // cull polygons that are off-screen or smaller than a pixel
        if (maxX < -60 || minX > w + 60 || maxY < -60 || minY > h + 60) return;
        if (maxX - minX < 1 && maxY - minY < 1) return;
        g.setColor(fogged ? fog(c, dsum / 4) : c);
    }
    public void box(double cx, double y, double cz, double bw, double bh, double bd, Color base) {
        double x0 = cx - bw / 2, x1 = cx + bw / 2, y1 = y + bh, z0 = cz - bd / 2, z1 = cz + bd / 2;
        double lt = pal.light;
        if (cam.getZ() < z0)
            quad(ColorUtil.scale(base, 0.78 * lt), x0, y, z0, x1, y, z0, x1, y1, z0, x0, y1, z0);
        if (cam.getX() < x0)
            quad(ColorUtil.scale(base, 0.60 * lt), x0, y, z0, x0, y, z1, x0, y1, z1, x0, y1, z0);
        if (cam.getX() > x1)
            quad(ColorUtil.scale(base, 0.90 * lt), x1, y, z0, x1, y, z1, x1, y1, z1, x1, y1, z0);
        if (cam.getY() > y1)
            quad(ColorUtil.scale(base, 1.00 * lt), x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1);
    }
}