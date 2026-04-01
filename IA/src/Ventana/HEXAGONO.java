package Ventana;
import java.awt.Color;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
public class HEXAGONO extends JFrame implements ActionListener{
    private JPanel PANEL;
    private JButton BOTON1;
    public HEXAGONO(){
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(155,155,255));
        
        PANEL=new JPanel();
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
        DibujarFlor D=new DibujarFlor(PANEL);
        D.Pintar();
    }
    }
public static void main(String args[]){
    HEXAGONO H=new HEXAGONO();
    H.setBounds(0,0,500,500);
    H.setVisible(true);
    H.setLocationRelativeTo(null);
	}
}