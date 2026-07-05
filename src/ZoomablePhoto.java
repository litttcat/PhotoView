import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

class ZoomablePhoto extends JComponent {
    private Image image;
    private int width, height;
    private float zoomFactor;
    private int rotation = 0;

    public void load(String filename) {
        unload();
        image = Toolkit.getDefaultToolkit().getImage(filename);
        MediaTracker mt = new MediaTracker(this);
        mt.addImage(image, 0);
        try {
            mt.waitForAll();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
        width = image.getWidth(null);
        height = image.getHeight(null);
        zoomFactor = 1.0f;
        setPreferredSize(new Dimension(width, height));
        revalidate();
        repaint();
    }

    public void unload() {
        if (image != null) {
            image = null;
            setPreferredSize(new Dimension(1, 1));
            revalidate();
            repaint();
        }
    }

    public void setZoomFactor(float factor) {
        zoomFactor = factor;
        setPreferredSize(new Dimension((int) (width * zoomFactor), (int) (height * zoomFactor)));
        revalidate();
        repaint();
    }

    public float getZoomFactor() {
        return zoomFactor;
    }

    public void rotate() {
        rotation = (rotation + 90) % 360;
        // 旋转时不改变宽高，保持原大小
        setPreferredSize(new Dimension((int) (width * zoomFactor), (int) (height * zoomFactor)));
        revalidate();
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            int ws = getWidth();
            int hs = getHeight();
            int wp = getPreferredSize().width;
            int hp = getPreferredSize().height;

            BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = bufferedImage.createGraphics();
            g2d.drawImage(image, 0, 0, null);
            g2d.dispose();

            BufferedImage rotatedImage = rotateImage(bufferedImage, rotation);

            g.drawImage(rotatedImage, (ws - wp) / 2, (hs - hp) / 2, wp, hp, null);
        }
    }

    private BufferedImage rotateImage(BufferedImage originalImage, int angle) {
        int w = originalImage.getWidth();
        int h = originalImage.getHeight();
        BufferedImage rotatedImage = new BufferedImage(w, h, originalImage.getType());
        Graphics2D g2d = rotatedImage.createGraphics();

        g2d.rotate(Math.toRadians(angle), w / 2, h / 2);
        g2d.drawImage(originalImage, 0, 0, null);
        g2d.dispose();

        return rotatedImage;
    }
}