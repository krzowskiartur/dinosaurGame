import javax.swing.*;
import java.awt.*;

public class MyGraphicsComponent extends JComponent {


    public Dimension getPreferredSize(){
        return new Dimension (30,100);
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D)g;
        g2d.setFont(new Font("SansSerif", Font.BOLD, 27));
        g2d.drawString("Dinozaur Game",290,30);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2d.drawString("S20522",365,60);
    }
}
