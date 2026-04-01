package Ventanas;
import javax.swing.*;
import java.awt.event.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
public class Galaxia extends JFrame implements ActionListener{
    private JPanel PANEL;
    private JButton BOTON1;
    public Galaxia(){
    setLayout(null);
    
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    PANEL =new JPanel();
    PANEL.setBounds(0,0,400,400);
    add(PANEL);
    
    BOTON1=new JButton();
    BOTON1.setBounds(10,450,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
            PintarGalaxia I=new PintarGalaxia(PANEL);
            I.Pintar();
        }
    }
    public static void main(String args[]){
    Galaxia P=new Galaxia();
    P.setBounds(0,0,500,500);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}
