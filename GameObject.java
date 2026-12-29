import java.io.ObjectInputFilter.Config;

import javax.swing.Renderer;

public abstract class GameObject {
    protected double x, y, z;
    protected boolean alive = true;

    protected GameObject(double x, double y, double z) {
        this.x = x; this.y = y; this.z = z;
    }
    public void update(double dt, double worldSpeed) {
        z -= worldSpeed * dt;
        if (z + extent() < Config.DESPAWN_Z) alive = false;
    }
    protected double extent() { return 0; }

    public abstract void render(Renderer r);

    public boolean highQuality() { return true; }

    public double sortZ() { return z; }
    public boolean isAlive() { return alive; }
    public void kill() { alive = false; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
}
