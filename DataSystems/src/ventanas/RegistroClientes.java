package ventanas;
import java.awt.*;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.event.*;
public class RegistroClientes extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8;
    private JButton BOTON1;
    String user="";
    private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4;
 public RegistroClientes(){
setLayout(null);
  setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
Login L=new Login();
user=L.user;

setTitle("Registrar nuevo cliente - Secion de "+user);

label1=new JLabel("Registro de Clientes");
label1.setFont(new Font("Andale Mono",1,20));
label1.setForeground(new Color(255,255,255));
label1.setBounds(100,0,300,60);
add(label1);

label2=new JLabel("Nombre");
label2.setForeground(new Color(255,255,255));
label2.setBounds(10,80,200,30);
add(label2);

TEXTO1=new JTextField();
TEXTO1.setForeground(new Color(255,255,255));
TEXTO1.setBackground(new Color(155,155,255));
TEXTO1.setBounds(10,130,200,30);
add(TEXTO1);

label3=new JLabel("email");
label3.setForeground(new Color(255,255,255));
label3.setBounds(10,180,200,30);
add(label3);

TEXTO2=new JTextField();
TEXTO2.setBackground(new Color(155,155,255));
TEXTO2.setForeground(new Color(255,255,255));
TEXTO2.setBounds(10,230,200,30);
add(TEXTO2);

label4=new JLabel("Telefono");
label4.setBounds(10,280,200,30);
label4.setForeground(new Color(255,255,255));
add(label4);

TEXTO3=new JTextField();
TEXTO3.setBackground(new Color(155,155,255));
TEXTO3.setForeground(new Color(255,255,255));
TEXTO3.setBounds(10,330,200,30);
add(TEXTO3);

label5=new JLabel("Direccion");
label5.setForeground(new Color(255,255,255));
label5.setBounds(10,380,200,30);
add(label5);

TEXTO4=new JTextField();
TEXTO4.setForeground(new Color(255,255,255));
TEXTO4.setBackground(new Color(155,155,255));
TEXTO4.setBounds(10,430,200,30);
add(TEXTO4);

ImageIcon imagen=new ImageIcon("src/images/add.png");

BOTON1=new JButton(imagen);
BOTON1.setBackground(new Color(240,240,240));
BOTON1.setBounds(300,130,120,120);
BOTON1.addActionListener(this);
add(BOTON1);

label6=new JLabel("Registrar Cliente");
label6.setForeground(new Color(255,255,255));
label6.setBounds(320,270,200,30);
add(label6);

label7=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
label7.setBounds(100,480,300,30);
add(label7);

label8=new JLabel();
label8.setBounds(0,0,500,550);
add(label8);

ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label8.getWidth(),label8.getHeight(),Image.SCALE_DEFAULT));
label8.setIcon(fondo);
repaint();

setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());

 }
 @Override
 public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
    String nombre=TEXTO1.getText().trim();
    String correo=TEXTO2.getText().trim();
    String telefono=TEXTO3.getText().trim();
    String dir=TEXTO4.getText().trim();          

    if(nombre.equals("")){
    TEXTO1.setBackground(new Color(255,0,0));
   // Error();
    }
    if(correo.equals("")){
    TEXTO2.setBackground(new Color(255,0,0));
     //   Error();
    }
    if(telefono.equals("")){
        TEXTO3.setBackground(new Color(255,0,0));
       // Error();
    }
    if(dir.equals("")){
        TEXTO4.setBackground(new Color(255,0,0));
        //Error();
    }
    if(dir.equals("") || nombre.equals("") || correo.equals("") || telefono.equals("")){
        Error();
    }
    if(!nombre.equals("") && !correo.equals("") && !telefono.equals("") && !dir.equals("")){
    
   try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("insert into clientes values (?,?,?,?,?,?)");
    pst.setString(1,"0");
    pst.setString(2,nombre);
    pst.setString(3,correo);
    pst.setString(4,telefono);
    pst.setString(5,dir);
    pst.setString(6,user);
    pst.executeUpdate();
    Correcto();
    
    }catch(Exception E){
    }
} 
}
 }
  public void Error(){
 JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
 }
  public void Correcto(){
  TEXTO1.setBackground(new Color(0,255,0));
  TEXTO2.setBackground(new Color(0,255,0));
  TEXTO3.setBackground(new Color(0,255,0));
  TEXTO4.setBackground(new Color(0,255,0));
 JOptionPane.showMessageDialog(null,"El cliente se registro con exito");
  }
    public static void main(String args[]){
     RegistroClientes R=new RegistroClientes();
     R.setResizable(false);
     R.setBounds(0,0,500,550);
     R.setVisible(true);
 R.setLocationRelativeTo(null);
 }   
}