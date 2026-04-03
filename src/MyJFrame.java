import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.util.*;

public class MyJFrame extends JFrame {

    static final String SCORE_FILE_PATH = "wyniki.txt";
    Game game;

    public MyJFrame() {

        setTitle("PROJEKT");
        getContentPane().setLayout(new BorderLayout());
        add(new MyGraphicsComponent(), BorderLayout.PAGE_START);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800,650);
        setLocationRelativeTo(null);
        add(setupCenter(), BorderLayout.CENTER);
        setVisible(true);

    }

    JComponent setupCenter() {

        JPanel centerPanel = new JPanel();
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0,0,30,0);
        centerPanel.setLayout(gridBagLayout);

        JButton button1 =  new JButton("Start");
        centerPanel.add(button1, gbc);
        button1.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new MyJFrame4());
            dispose();
        });

        JButton button2 =  new JButton("Score");
        centerPanel.add(button2, gbc);
        button2.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new MyJFrame3());
            dispose();
        });

        JButton button3 =  new JButton("Exit");
        button3.addActionListener(e -> System.exit(0));

        centerPanel.add(button3, gbc);

        return centerPanel;
    }
    ///////////////////// SCORE  //////////////////////////////////////////////
    public static class MyJFrame3 extends JFrame {
        public MyJFrame3() {
            setTitle("PROJEKT");
            add(new MyGraphiscComponent2(), BorderLayout.PAGE_START);

            DefaultListModel<ListaWynikow2> listModel = new DefaultListModel<>();

            try {
                File myObj = new File(SCORE_FILE_PATH);
                Scanner myReader = new Scanner(myObj);
                int number = 1;
                while (myReader.hasNextLine()) {
                    String data = myReader.nextLine();
                    ListaWynikow2 a = new ListaWynikow2(number+"", Integer.parseInt(data));
                    number++;
                    listModel.addElement(a);
                   //System.out.println(data);
                }
                myReader.close();
            } catch (FileNotFoundException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }

            JList<ListaWynikow2> countryList = new JList<>(listModel);
            add(new JScrollPane(countryList));

            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setSize(800,650);
            setLocationRelativeTo(null);
            setVisible(true);
        }
    }
    /////////////////////     GRA   //////////////////////////////////////////////
    public class MyJFrame4 extends JFrame implements KeyListener{
                // private int timeOfGameInSec = 0;

                public MyJFrame4() {
                    setSize(800,650);
                    setLocationRelativeTo(null);
                    setVisible(true);
                    game = new Game(this);
                    game.startGame();
                    addKeyListener(this);


                }

                @Override
                public void paint(Graphics g) {
                    super.paint(g);
            game.printFrame(g);
        }

        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyPressed(KeyEvent e) {
            int keyCode = e.getKeyCode();
            if(keyCode == ' ')
            {
                game.jump();
            }

        }

        @Override
        public void keyReleased(KeyEvent e) {

        }
    }


}