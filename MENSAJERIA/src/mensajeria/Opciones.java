package mensajeria;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
public class Opciones extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8;
    private JButton BOTON1,BOTON2,BOTON3;
    public Opciones(){
        setLayout(null);
        
        setTitle("Opciones");
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        label1=new JLabel("Opciones");
        label1.setFont(new Font("Andale Mono",1,40));
        label1.setBounds(300,0,300,60);
        add(label1);
        
        BOTON1=new JButton();
        BOTON1.setBounds(20,80,200,120);
        BOTON1.addActionListener(this);
        add(BOTON1);
        
        ImageIcon en=new ImageIcon("src/images/Recibidos.png");
        Icon enviar=new ImageIcon(en.getImage().getScaledInstance(BOTON1.getWidth(), BOTON1.getHeight(), Image.SCALE_DEFAULT));
        BOTON1.setIcon(enviar);
        repaint();
        
        label2=new JLabel("Enviar");
        label2.setFont(new Font("Andale Mono",1,20));
        label2.setBounds(50,220,300,30);
        add(label2);
        
        BOTON2=new JButton();
        BOTON2.setBounds(250,80,200,120);
        BOTON2.addActionListener(this);
        add(BOTON2);
       
        
        ImageIcon re=new ImageIcon("src/images/Re.png");
        Icon recibidos=new ImageIcon(re.getImage().getScaledInstance(BOTON2.getWidth(),BOTON2.getHeight(),Image.SCALE_DEFAULT));
        BOTON2.setIcon(recibidos);
        repaint();
        
        label3=new JLabel("Recibidos");
        label3.setFont(new Font("Andale Mono",1,20));
        label3.setBounds(280,220,300,30);
        add(label3);
        
  
      
        BOTON3=new JButton();
        BOTON3.setBounds(480,80,200,120);
        BOTON3.addActionListener(this);
        add(BOTON3);
        
        ImageIcon con=new ImageIcon("src/images/configuracion.png");
        Icon configuracion=new ImageIcon(con.getImage().getScaledInstance(BOTON3.getWidth(),BOTON3.getHeight(),Image.SCALE_DEFAULT));
        BOTON3.setIcon(configuracion);
        repaint();

        label4=new JLabel("Configuracion");
        label4.setFont(new Font("Andale Mono",1,20));
        label4.setBounds(510,220,300,30);
        add(label4);

        
        label5=new JLabel("Creado por Emmanuel Acoltzi Bautista");
        label5.setBounds(300,270,300,30);
        add(label5);
     
        setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
        
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
         EnviarMensaje E=new EnviarMensaje();
    E.setBounds(0,0,500,500);
    E.setVisible(true);
    E.setLocationRelativeTo(null);
        this.setVisible(false);
    }
    if(A.getSource()==BOTON2){
RecibirMensaje R=new RecibirMensaje();
R.setBounds(0,0,500,600);
R.setVisible(true);
R.setLocationRelativeTo(null);
        this.setVisible(false);
    }
        if(A.getSource()==BOTON3){
         Configuracion C=new Configuracion();
    C.setBounds(0,0,600,510);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    this.setVisible(false);
    }
    }
 public static void main(String args[]){
 Opciones O=new Opciones();
 O.setBounds(0,0,800,320);
 O.setVisible(true);
 O.setResizable(false);
 O.setLocationRelativeTo(null);
 }   
}