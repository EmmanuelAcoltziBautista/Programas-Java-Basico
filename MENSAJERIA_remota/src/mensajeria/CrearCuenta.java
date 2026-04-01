package mensajeria;
import javax.swing.*;
import clases.Conexiones;
import java.sql.*;
import java.awt.event.*;
import java.awt.*;
public class CrearCuenta extends JFrame implements ActionListener{
private JLabel label0,label1,label2,label3,label4,label5;
private JTextField TEXTO1,TEXTO2,TEXTO3;
private JButton BOTON1;
int id;
private JPasswordField CONTRASENA1,CONTRASENA2;
    public CrearCuenta(){
 setLayout(null);
 
 setTitle("Crear cuenta");
 
 label0=new JLabel("Crear cuenta");
 label0.setFont(new Font("Andale Mono",1,20));
 label0.setBounds(100,0,300,30);
 add(label0);
 
 
 label1=new JLabel("Ingresa tu nombre");
 label1.setFont(new Font("Andale Mono",1,15));
 label1.setBounds(10,70,300,30);
 add(label1);
 
 TEXTO1=new JTextField();
 TEXTO1.setFont(new Font("Andale Mono",1,15));
 TEXTO1.setHorizontalAlignment(JTextField.CENTER);
 TEXTO1.setBounds(10,120,200,30);
 add(TEXTO1);
 
 label2=new JLabel("Ingresa tu correo electronico");
 label2.setBounds(10,170,400,30);
 label2.setFont(new Font("Andale Mono",1,15));
 add(label2);
 
 TEXTO2=new JTextField();
 TEXTO2.setFont(new Font("Andale Mono",1,15));
 TEXTO2.setHorizontalAlignment(JTextField.CENTER);
 TEXTO2.setBounds(10,220,200,30);
 add(TEXTO2);
 
 label3=new JLabel("Crea una contrasena");
 label3.setFont(new Font("Andale Mono",1,15));
 label3.setBounds(10,270,200,30);
 add(label3);
 
 CONTRASENA1=new JPasswordField();
 CONTRASENA1.setBounds(10,320,200,30);
 CONTRASENA1.setFont(new Font("Andale Mono",1,15));
 CONTRASENA1.setHorizontalAlignment(JPasswordField.CENTER);
 add(CONTRASENA1);
 
 label4=new JLabel("Confirma la contrasena");
 label4.setFont(new Font("Andale Mono",1,15));
 label4.setBounds(10,370,200,30);
 add(label4);
 
 CONTRASENA2=new JPasswordField();
 CONTRASENA2.setFont(new Font("Andale Mono",1,15));
CONTRASENA2.setHorizontalAlignment(JPasswordField.CENTER);
 CONTRASENA2.setBounds(10,420,200,30);
 add(CONTRASENA2);
 
 BOTON1=new JButton("Crear cuenta");
 BOTON1.setFont(new Font("Andale Mono",1,15));
 BOTON1.setBounds(10,470,200,30);
 BOTON1.addActionListener(this);
 add(BOTON1);
 
 label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
 label5.setBounds(10,520,300,30);
 //label5.setFont(new Font("Andale Mono",1,20));
 add(label5);
 
 setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
 
 setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
 
 }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
    String nombre=TEXTO1.getText().trim();
    String correo=TEXTO2.getText().trim();
    String CON1=CONTRASENA1.getText();
    String CON2=CONTRASENA2.getText();
    if(nombre.equals("")){
        TEXTO1.setBackground(new Color(255,0,0));
    }  
    if(correo.equals("")){
         TEXTO2.setBackground(new Color(255,0,0));
    }
    if(CON1.equals("")){
     CONTRASENA1.setBackground(new Color(255,0,0));
    }
    if(CON2.equals("")){
     CONTRASENA2.setBackground(new Color(255,0,0));
    }
    if(nombre.equals("") || correo.equals("") || CON1.equals("") || CON2.equals("")){
        JOptionPane.showMessageDialog(null,"debes de llenar todos los campos");
        }
       
    
         if(!nombre.equals("") && !correo.equals("") && CON1.equals(CON2)){
     try{
     Connection cn=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/me","root","");
     PreparedStatement pst=cn.prepareStatement("insert into USUARIOS values (?,?,?,?)");
    pst.setString(1,"0");
    pst.setString(2,nombre);
    pst.setString(3,correo);
    pst.setString(4,CON1);
    pst.executeUpdate();
       Correcto();
       cn.close();
     }catch(SQLException E){
     System.err.println(E);
     }
          try{
          Connection cn1=DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
          PreparedStatement pst=cn1.prepareStatement("select id from USUARIOS where NOMBRE='"+nombre+"'");
          ResultSet rs=pst.executeQuery();
          if(rs.next()){
          id=rs.getInt("id");
          JOptionPane.showMessageDialog(null,"Este es tu numero de usuario recuerdalo para poder acceder a tu cuenta  '"+id+"'");
          }
          cn1.close();
          }catch(Exception E){}
         
         }
    }
    }
    public void Correcto(){
        TEXTO1.setBackground(new Color(0,255,0));
        TEXTO2.setBackground(new Color(0,255,0));
        CONTRASENA1.setBackground(new Color(0,255,0));
        CONTRASENA2.setBackground(new Color(0,255,0));
   JOptionPane.showMessageDialog(null,"La cuenta se creo con exito");
   this.dispose();
    }
    public static void main(String args[]){
    CrearCuenta C=new CrearCuenta();
    C.setBounds(0,0,500,600);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    }
}
