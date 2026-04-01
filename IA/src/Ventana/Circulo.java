package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Circulo extends JFrame implements ActionListener{
private JPanel PANEL;
private JButton BOTON1;
    public Circulo(){
setLayout(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);

PANEL=new JPanel();
PANEL.setBounds(0,0,500,500);
add(PANEL);

BOTON1=new JButton("Imprimir");
BOTON1.setBounds(10,530,200,30);
BOTON1.addActionListener(this);
add(BOTON1);

}
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
    
    PintarCirculo P=new PintarCirculo(PANEL);
    P.pintar();
    }
    }
public static void main(String args[]){
    
Circulo C=new Circulo();
C.setBounds(0,0,500,500);
C.setLocationRelativeTo(null);
C.setVisible(true);
}}
