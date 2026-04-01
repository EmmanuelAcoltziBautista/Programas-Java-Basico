package ventanas;
import javax.swing.*;
import clases.Conexion;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
public class Tecnico extends JFrame implements ActionListener{
   private JLabel label1,label2,label3,label4,label5,label6;
private JButton BOTON1,BOTON2,BOTON3;
public static String user="";  
int secion;
public static int id;
public Tecnico(){
   setLayout(null); 
  Administrador Ad=new Administrador();
  secion=Ad.secion_usuario; 
  
  if(secion==1){
  setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
  }else {
  setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
  }
  
  
   label1=new JLabel();
   label1.setFont(new Font("Andale Mono",1,20));
   label1.setForeground(new Color(255,255,255));
   label1.setBounds(10,0,400,60);
   add(label1);
   
   ImageIcon im1=new ImageIcon("src/images/apoyo-tecnico.png");
   
   BOTON1=new JButton(im1);
   BOTON1.setBackground(new Color(240,240,240));
   BOTON1.setBounds(50,80,120,120);
   BOTON1.addActionListener(this);
   add(BOTON1);
   
   label2=new JLabel("Gestion de equipo");
   label2.setForeground(new Color(255,255,255));
   label2.setBounds(50,220,300,30);
   add(label2);
   
   ImageIcon im2=new ImageIcon("src/images/grafica.png");
   
   BOTON2=new JButton(im2);
   BOTON2.setBackground(new Color(240,240,240));
   BOTON2.setBounds(240,80,120,120);
   BOTON2.addActionListener(this);
   add(BOTON2);
   
   label3=new JLabel("Grafica de estatus");
   label3.setForeground(new Color(255,255,255));
   label3.setBounds(240,220,300,30);
   add(label3);
   
   ImageIcon im3=new ImageIcon("src/images/grafica.png");
   
   BOTON3=new JButton(im3);
   BOTON3.setBackground(new Color(240,240,240));
   BOTON3.setBounds(440,80,120,120);
   BOTON3.addActionListener(this);
   add(BOTON3);
   
   label4=new JLabel("Grafica de marcas");
   label4.setForeground(new Color(255,255,255));
   label4.setBounds(440,220,300,30);
   add(label4);
   
   label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
   label5.setBounds(100,270,300,30);
   add(label5);
   
   label6=new JLabel();
   label6.setBounds(0,0,600,400);
   add(label6);
   
   ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
   Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label6.getWidth(),label6.getHeight(),Image.SCALE_DEFAULT));
   label6.setIcon(fondo);
   repaint();
  
  setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage()); 
   
  Login l=new Login();
  user=l.user;
  
  setTitle("Tecnico - Secion de "+user);
  
  try{
  Connection cn=Conexion.conectar();
  PreparedStatement pst=cn.prepareStatement("select nombre_usuario,id_usuario from usuarios where username='"+user+"'");
  ResultSet rs=pst.executeQuery();
  if(rs.next()){
      label1.setText("Bienvenido "+rs.getString("nombre_usuario"));
      id=rs.getInt("id_usuario");
  }
  }catch(Exception E){} 
  
    }
   public void actionPerformed(ActionEvent A){
   if(A.getSource()==BOTON1){
    GestionEquipos G=new GestionEquipos();
    G.setBounds(0,0,600,600);
    G.setVisible(true);
    G.setLocationRelativeTo(null);
    G.setResizable(false);
   }
if(A.getSource()==BOTON2){
     GraficaDeEstatus G=new GraficaDeEstatus();
        G.setBounds(0,0,700,600);
        G.setVisible(true);
        G.setResizable(false);
        G.setLocationRelativeTo(null);
}
if(A.getSource()==BOTON3){
     GraficaDeMarcas G=new GraficaDeMarcas();
    G.setBounds(0,0,700,650);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);
}
   }
    public static void main(String args[]){
   Tecnico T=new Tecnico();
   T.setBounds(0,0,600,400);
   T.setVisible(true);
   T.setLocationRelativeTo(null);
   T.setResizable(false);
    }
}
