package Ventanas;
import javax.swing.*;
import java.awt.event.*;
public class Principal extends JFrame implements ActionListener{
    private JPanel PANEL;
    private JButton BOTON1;
    public Principal(){
    setLayout(null);
    
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    PANEL =new JPanel();
    PANEL.setBounds(0,0,500,500);
    add(PANEL);
    
    BOTON1=new JButton();
    BOTON1.setBounds(10,600,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
            Impresion I=new Impresion(PANEL);
            I.pintar();
        }
    }
    public static void main(String args[]){
    Principal P=new Principal();
    P.setBounds(0,0,500,500);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}
