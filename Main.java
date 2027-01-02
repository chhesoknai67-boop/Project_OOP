import javax.swing.JFrame;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Subway Rush 3D");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    public boolean project(double wx, double wy, double wz, double[] out) {
        toCamera(wx, wy, wz, out);
        if (out[2] < NEAR) return false;
        double s = focal / out[2];
        out[0] = cx + out[0] * s;
        out[1] = cy - out[1] * s;
        return true;
    }
}