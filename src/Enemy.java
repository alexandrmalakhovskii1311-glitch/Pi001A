import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Enemy {
    public int x = 300;
    public int y = 50;
    public int dx = 4;
    public int hp = 2;
    public double angle = 180;
    public boolean IsVisible = true;
    public BufferedImage image;

    public Enemy() {
        try {
            image = ImageIO.read(new File("src/ship.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

