import java.awt.Frame;
import java.awt.Graphics;

public class GraphicsDemo extends Frame {

    public GraphicsDemo() {
        setTitle("Graphics Demo");
        setSize(400, 400);
        setVisible(true);
    }

    public void paint(Graphics g) {
        g.drawLine(50, 50, 200, 50);
        g.drawRect(50, 80, 100, 60);
        g.drawOval(50, 160, 100, 60);
    }

    public static void main(String[] args) {
        new GraphicsDemo();
    }
}