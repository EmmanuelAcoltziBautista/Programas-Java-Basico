package Ventanas;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
public class Menu extends JFrame implements ActionListener{
    private JButton BOTON1,BOTON2,BOTON3,BOTON4;
    private JLabel label1,label2,label3,label4,label5,label6;
    public Menu(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    setTitle("Menu:");
    
    label1=new JLabel("Menu de opciones");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setForeground(new Color(255,255,255));
    label1.setBounds(100,0,200,30);
    add(label1);
    
    BOTON1=new JButton();
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setBounds(10,80,150,120);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    ImageIcon bo1=new ImageIcon("src/ventanas/enviar.png");
    Icon b1=new ImageIcon(bo1.getImage().getScaledInstance(BOTON1.getWidth(), BOTON1.getHeight(), Image.SCALE_DEFAULT));
    BOTON1.setIcon(b1);
    
    label2=new JLabel("Enviar EarthCoins");
    label2.setForeground(new Color(255,255,255));
    label2.setBounds(25,220,200,30);
    add(label2);
    
    BOTON2=new JButton();
    BOTON2.setBackground(new Color(155,155,255));
    BOTON2.setBounds(170,80,150,120);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    ImageIcon bo2=new ImageIcon("src/ventanas/ico.png");
    Icon b2=new ImageIcon(bo2.getImage().getScaledInstance(BOTON2.getWidth(), BOTON2.getHeight(), Image.SCALE_DEFAULT));
    BOTON2.setIcon(b2);
    
    label3=new JLabel("Tus EarthCoins");
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(185,220,200,30);
    add(label3);
    
    BOTON3=new JButton();
    BOTON3.setBackground(new Color(155,155,255));
    BOTON3.setBounds(330,80,150,120);
    BOTON3.addActionListener(this);
    add(BOTON3);
    
    ImageIcon bo3=new ImageIcon("src/ventanas/configuracion.png");
    Icon b3=new ImageIcon(bo3.getImage().getScaledInstance(BOTON3.getWidth(), BOTON3.getHeight(), Image.SCALE_DEFAULT));
    BOTON3.setIcon(b3);
    
    label4=new JLabel("Configuracion");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(335,220,200,30);
    add(label4);
    
    BOTON4=new JButton("Cerrar seción");
    BOTON4.setBounds(10,30,200,30);
    BOTON4.setFont(new Font("Andale Mono",1,20));
    BOTON4.setForeground(new Color(255,255,255));
    BOTON4.setBackground(new Color(155,155,255));
    BOTON4.addActionListener(this);
    add(BOTON4);
    
    label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label5.setForeground(new Color(255,255,255));
    label5.setBounds(100,270,300,30);
    add(label5);
    
label6=new JLabel();
label6.setBounds(0,0,500,500);
add(label6);

ImageIcon im=new ImageIcon("src/ventanas/2.png");
Icon i=new ImageIcon(im.getImage().getScaledInstance(label6.getWidth(),label6.getHeight(),Image.SCALE_DEFAULT));
    label6.setIcon(i);
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
     TransferirSaldo T=new TransferirSaldo();
        T.setBounds(0,0,500,500);
        T.setVisible(true);
        T.setLocationRelativeTo(null);
        T.setResizable(false);
        this.setVisible(false);
    }
    if(A.getSource()==BOTON2){
         SaldoTotal S=new SaldoTotal();
     S.setBounds(0,0,500,600);
     S.setLocationRelativeTo(null);
     S.setVisible(true);
     S.setResizable(false);
     this.setVisible(false);
    }
if(A.getSource()==BOTON3){
Configuracion C=new Configuracion();
    C.setBounds(0,0,700,700);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    C.setResizable(false);
    
    this.setVisible(false);
}
if(A.getSource()==BOTON4){
        IniciarSecion I=new IniciarSecion();
        I.setBounds(0,0,500,700);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
        this.setVisible(false);
}
    }
    public static void main(String args[]){
        Menu M=new Menu();
        M.setBounds(0,0,500,500);
        M.setLocationRelativeTo(null);
        M.setVisible(true);
        M.setResizable(false);
    }
}
