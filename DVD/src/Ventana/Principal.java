package Ventana;
/*
Creado por Emmanuel Acoltzi Bautista
Fecha de creacion: 20/11/2023 
Correo electronico: basedeemma@gmail.com
*/
import Ventana.Pintar;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Principal extends JFrame implements ActionListener{
    private JPanel PANEL;
    private JButton BOTON1;
public Principal(){

    setLayout(null);
    setTitle("Aleatorio");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    //lo que va a tener la ventana
    PANEL=new JPanel();
    PANEL.setBounds(0,0,400,400);
    add(PANEL);
    
    BOTON1=new JButton("Dibujar");
    BOTON1.setBounds(0,450,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
}
@Override
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){//si presiona el boton que empieze
    Pintar p=new Pintar(PANEL);
    p.Dibujar();
}
}
    public static void main(String args[]){
    Principal P=new Principal();//la estructura de la ventana
    P.setBounds(0,0,500,600);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}
