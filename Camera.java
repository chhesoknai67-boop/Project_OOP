public class Camera {
    public static final double NEAR = 0.4;

    private double x = 0;
    private final double y = 4.3, z = -8.0;
    private final double pitch = 0.20;
    private final double cosP = Math.cos(pitch), sinP = Math.sin(pitch);
    private double focal = 720;
    private int cx = 640, cy = 400;
}
