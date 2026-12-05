import java.awt.*;
import javax.swing.*;

public class GameImage extends JPanel{
    //extends JPanel make GameImage act like a JPanel (GameImage IS-A JPanel)
    private final String name;
    private final int width;
    private final int height;
    private final ImageIcon orginalImage;
    private final JLabel resizedImage;

    public GameImage(String n, double w, double h){
        name = n;
        width = (int)w;
        height = (int)h;

        orginalImage = new ImageIcon(getClass().getResource("Assets/" + name));
        resizedImage = new JLabel(new ImageIcon(orginalImage.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH)));
        setVisible(true);
        add(resizedImage);
    }

    public void setImage(String name){
        ImageIcon newImage = new ImageIcon(getClass().getResource("Assets/" + name));
        ImageIcon resizedNewImage = new ImageIcon(newImage.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH));
        resizedImage.setIcon(resizedNewImage);
    }
}