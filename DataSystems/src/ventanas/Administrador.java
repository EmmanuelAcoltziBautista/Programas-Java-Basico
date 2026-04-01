package ventanas;
import java.sql.*;
import java.awt.*;
import javax.swing.*;
import clases.Conexion;
import java.awt.event.*;
public class Administrador extends JFrame implements ActionListener{
  private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9,label10;
  private JButton BOTON1,BOTON2,BOTON3,BOTON4,BOTON5,BOTON6;
  String user="",nombre_usuario="";
public static int secion_usuario;  
  public Administrador(){
  setLayout(null);
  setDefaultCloseOperation(EXIT_ON_CLOSE);
  setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
  
   label1=new JLabel();
 label1.setForeground(new Color(255,255,255));
 label1.setFont(new Font("Andale Mono",1,20));
   label1.setBounds(10,10,500,60);
 add(label1);
 
  Login v=new Login();
  user=v.user;
    setTitle("Administrador Secion de "+user);
  secion_usuario=1;
  
    try{
    Connection cn=Conexion.conectar();
  PreparedStatement pst=cn.prepareStatement("select nombre_usuario from usuarios where username='"+user+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        nombre_usuario=rs.getString("nombre_usuario");
        label1.setText(nombre_usuario);
    }
    }catch(Exception E){
    System.err.println("Error "+E);
    }
  
 
  
  ImageIcon i1=new ImageIcon("src/images/addUser.png");
   BOTON1=new JButton(i1);
  BOTON1.setBackground(new Color(240,240,240));
   BOTON1.setBorderPainted(false);
  BOTON1.setBounds(40,80,120,100);
  BOTON1.addActionListener(this);
  add(BOTON1);
  
  
  label4=new JLabel("Registrar Usuario");
  label4.setForeground(new Color(255,255,255));
  label4.setBounds(40,200,200,30);
  add(label4);
  
  
  ImageIcon i2=new ImageIcon("src/images/informationuser.png");
  BOTON2=new JButton(i2);
  BOTON2.setBackground(new Color(240,240,240));
  BOTON2.setBounds(260,80,120,100);
  BOTON2.addActionListener(this);
  add(BOTON2);
  
  label5=new JLabel("Gertionar Usuarios");
  label5.setBounds(260,200,200,30);
 label5.setForeground(new Color(255,255,255));
  add(label5);
  
  
  ImageIcon i3=new ImageIcon("src/images/creatividad.png");
  BOTON3=new JButton(i3);
  BOTON3.setBackground(new Color(240,240,240));
  BOTON3.setBounds(500,80,120,100);
  BOTON3.addActionListener(this);
  add(BOTON3);
  
  label6=new JLabel("Creatividad");
  label6.setForeground(new Color(255,255,255));
  label6.setBounds(500,200,200,30);
  add(label6);
  
  
  ImageIcon i4=new ImageIcon("src/images/capturista.png");
  BOTON4=new JButton(i4);
  BOTON4.setBackground(new Color(240,240,240));
  BOTON4.setBounds(40,270,120,100);
  BOTON4.addActionListener(this);
  add(BOTON4);
  
  label7=new JLabel("Panel vista capturista");
  label7.setBounds(40,390,200,30);
  label7.setForeground(new Color(255,255,255));
  add(label7);
  
  
  ImageIcon i5=new ImageIcon("src/images/tecnico.png");
  BOTON5=new JButton(i5);
  BOTON5.setBackground(new Color(240,240,240));
  BOTON5.setBounds(260,270,120,100);
  BOTON5.addActionListener(this);
  add(BOTON5);
  
  label8=new JLabel("Panel vista tecnico");
  label8.setBounds(260,390,200,30);
  label8.setForeground(new Color(255,255,255));
  add(label8);
  
  
  ImageIcon i6=new ImageIcon("src/images/geekipedia.png");
  BOTON6=new JButton(i6);
  BOTON6.setBackground(new Color(240,240,240));
  BOTON6.setBounds(500,270,120,100);
  BOTON6.addActionListener(this);
  add(BOTON6);
  
  label9=new JLabel("Acerca de");
  label9.setForeground(new Color(255,255,255));
  label9.setBounds(500,390,200,30);
  add(label9);
  
  label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
  label2.setBounds(200,440,300,30);
  add(label2);
  
  
  label3=new JLabel();
  label3.setBounds(0,0,1200,500);
  add(label3);
  
  ImageIcon fondo=new ImageIcon("src/images/wallpaperPrincipal.jpg");
  Icon icono=new ImageIcon(fondo.getImage().getScaledInstance(label3.getWidth(),label3.getHeight(),Image.SCALE_DEFAULT));
  label3.setIcon(icono);
  this.repaint();
  }
  @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
Registrarusuarios R=new Registrarusuarios();
    R.setBounds(0,0,600,600);
R.setResizable(false);
    R.setVisible(true);
R.setLocationRelativeTo(null);
    }
    
    if(A.getSource()==BOTON2){
         GestionarUsuarios G=new GestionarUsuarios();
    G.setBounds(0,0,650,380);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);
    }
  if(A.getSource()==BOTON4){
    Capturista C=new Capturista();
        C.setBounds(0,0,600,330);
        C.setVisible(true);
        C.setResizable(false);
    C.setLocationRelativeTo(null);
  }  
  if(A.getSource()==BOTON5){
   Tecnico T=new Tecnico();
   T.setBounds(0,0,600,400);
   T.setVisible(true);
   T.setLocationRelativeTo(null);
   T.setResizable(false);  
  }
if(A.getSource()==BOTON6){
     AcercaDe E=new AcercaDe();
        E.setBounds(0,0,500,250);
        E.setVisible(true);
        E.setResizable(false);
        E.setLocationRelativeTo(null);
}
    }
    public static void main(String args[]){
        Administrador A=new Administrador();
        A.setBounds(0,0,650,520);
        A.setLocationRelativeTo(null);
        A.setResizable(false);
        A.setVisible(true);
    }
}