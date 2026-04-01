package Window;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Terrain extends JFrame implements KeyListener {

    private JPanel PANEL;
    private JLabel label1;
    private int x=250;
    private int y = 250;
    int time=5;
        int jump=50;
        int width=250;
        int heigth1=250;
        

    public Terrain() {
        setLayout(null);
        addKeyListener(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        PANEL = new JPanel();
        PANEL.setBounds(0, 0, 500, 500);
        add(PANEL);
       

    }
 public void Laser(){
      DrawTerrain das = new DrawTerrain(PANEL, x, y);
            Random random=new Random();
            int number=random.nextInt(3)+1;
            if(number==2){
            das.Obstacules();
   }
}
            //da.Gravity();
 //           draw.Obstacules();

 @Override
    public void keyTyped(KeyEvent e) {
        
    
    }
    @Override
    public void keyPressed(KeyEvent e) {
        // System.out.println("la tecla es: "+e.getKeyCode());
        
        if (e.getExtendedKeyCode() == KeyEvent.VK_UP) {
            //  System.out.println("1");
// DrawTerrain draw = new DrawTerrain(PANEL, x, y);

  //          draw.Gravity();
            
           
        }
        

    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
    
    public int Object(Graphics g) {
        super.Object(g);
        
        Graphics2D gr = (Graphics2D) g;
        gr.setColor(new Color(0, 0, 0));
        
        
        for (int i = 0; i <= jump; i++) {
            
            gr.clearRect(0, 0, 250,250);
            y -= 1;

            gr.fillOval(x, y, 10, 10);
            try {
                Thread.sleep(time);
            } catch (Exception E) {
            }
        }

        for (int i = 0; i <= jump; i++) {
            gr.clearRect(0, 0, 250,250);
            y += 1;

            gr.fillOval(x, y, 10, 10);
            try {
                Thread.sleep(time);
            } catch (Exception E) {
            }
        }
    }


    public static void main(String args[]) {
        Terrain Te = new Terrain();
        Te.setBounds(0, 0, 500, 500);
        Te.setVisible(true);
        Te.setLocationRelativeTo(null);
    }

}


