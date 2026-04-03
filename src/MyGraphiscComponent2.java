import javax.swing.*;
import java.awt.*;

public class MyGraphiscComponent2 extends JComponent {

    public Dimension getPreferredSize(){
        return new Dimension (30,60);
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D)g;
        g2d.setFont(new Font("SansSerif", Font.BOLD, 27));
        g2d.drawString("SCORE",340,30);

    }

}
