package ventanas;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class InformacionUsuario extends JFrame implements ActionListener{
String user="";
String usuario="";
int ID;
private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9,label10;
private JButton BOTON1,BOTON2;
private JComboBox COMBO1,COMBO2;
private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4,TEXTO5,TEXTO6,TEXTO7;
public InformacionUsuario(){
setLayout(null);
Login L=new Login();
user=L.user;
GestionarUsuarios G=new GestionarUsuarios();
usuario=G.user_update;
setTitle("Informacion del usuario "+usuario+" -Secion de "+user);

label1=new JLabel("Informacion del usuario "+usuario);
label1.setFont(new Font("Andale Mono",1,20));
label1.setForeground(new Color(255,255,255));
label1.setBounds(100,0,500,60);
add(label1);
    
label2=new JLabel("Nombre");
label2.setForeground(new Color(255,255,255));
label2.setBounds(10,80,200,30);
add(label2);


TEXTO1=new JTextField();
TEXTO1.setHorizontalAlignment(JTextField.CENTER);
TEXTO1.setBackground(new Color(155,155,255));
TEXTO1.setForeground(new Color(255,255,255));
TEXTO1.setBounds(10,130,200,30);
add(TEXTO1);

label3=new JLabel("Em@il:");
label3.setForeground(new Color(255,255,255));
label3.setBounds(10,180,200,30);
add(label3);

TEXTO2=new JTextField();
TEXTO2.setForeground(new Color(255,255,255));
TEXTO2.setHorizontalAlignment(JTextField.CENTER);
TEXTO2.setBackground(new Color(155,155,255));
TEXTO2.setBounds(10,230,200,30);
add(TEXTO2);

label4=new JLabel("Telefono:");
label4.setForeground(new Color(255,255,255));
label4.setBounds(10,280,200,30);
add(label4);

TEXTO3=new JTextField();
TEXTO3.setForeground(new Color(255,255,255));
TEXTO3.setHorizontalAlignment(JTextField.CENTER);
TEXTO3.setBackground(new Color(155,155,255));
TEXTO3.setBounds(10,320,200,30);
add(TEXTO3);

label5=new JLabel("Permisos de:");
label5.setForeground(new Color(255,255,255));
label5.setBounds(10,370,200,30);
add(label5);

COMBO1=new JComboBox();
COMBO1.addItem("Administrador");
COMBO1.addItem("Capturista");
COMBO1.addItem("Tecnico");
COMBO1.setBounds(10,420,150,30);
add(COMBO1);

label6=new JLabel("Username");
label6.setForeground(new Color(255,255,255));
label6.setBounds(300,80,200,30);
add(label6);

TEXTO4=new JTextField();
TEXTO4.setText(usuario);
TEXTO4.setHorizontalAlignment(JTextField.CENTER);
TEXTO4.setForeground(new Color(255,255,255));
TEXTO4.setBackground(new Color(155,155,255));
TEXTO4.setBounds(300,130,200,30);
add(TEXTO4);


label7=new JLabel("Estatus");
label7.setForeground(new Color(255,255,255));
label7.setBounds(300,180,200,30);
add(label7);

COMBO2=new JComboBox();
COMBO2.addItem("Activo");
COMBO2.addItem("Inactivo");
COMBO2.setBounds(300,230,150,30);
add(COMBO2);

label8=new JLabel("Registrado por:");
label8.setBounds(300,280,200,30);
label8.setForeground(new Color(255,255,255));
add(label8);

TEXTO5=new JTextField();
TEXTO5.setEditable(false);
TEXTO5.setHorizontalAlignment(JTextField.CENTER);
TEXTO5.setForeground(new Color(255,255,255));
TEXTO5.setBackground(new Color(155,155,255));
TEXTO5.setBounds(300,330,200,30);
add(TEXTO5);

BOTON1=new JButton("Actualizar usuario");
BOTON1.setBorderPainted(false);
BOTON1.setForeground(new Color(255,255,255));
BOTON1.setBackground(new Color(155,155,255));
BOTON1.setBounds(300,380,200,30);
BOTON1.addActionListener(this);
add(BOTON1);

BOTON2=new JButton("Restaurar password");
BOTON2.setBounds(300,430,200,30);
BOTON2.setBackground(new Color(155,155,255));
BOTON2.setForeground(new Color(255,255,255));
BOTON2.setBorderPainted(false);
BOTON2.addActionListener(this);
add(BOTON2);

label9=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
label9.setBounds(200,530,500,30);
label9.setForeground(new Color(255,255,255));
add(label9);

setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());

try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select * from usuarios where username='"+usuario+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        ID=rs.getInt("id_usuario");
    TEXTO1.setText(rs.getString("nombre_usuario"));   
    TEXTO2.setText(rs.getString("email"));
    TEXTO3.setText(rs.getString("telefono"));
    TEXTO5.setText(rs.getString("registrado_por"));
    
    COMBO1.setSelectedItem(rs.getString("tipo_nivel"));
    COMBO2.setSelectedItem(rs.getString("estatus"));
    }
cn.close();
}catch(Exception E){}


label10=new JLabel();
label10.setBounds(0,0,600,600);
add(label10);

ImageIcon imagen=new ImageIcon("src/images/wallpaperPrincipal.jpg");
Icon i=new ImageIcon(imagen.getImage().getScaledInstance(label10.getWidth(),label10.getHeight(),Image.SCALE_DEFAULT));
label10.setIcon(i);
repaint();




    }
public void campos(){
JOptionPane.showMessageDialog(null,"DEBES DE LLENAR TODOS LOS CAMPOS");
}
public void exito(){
TEXTO1.setBackground(new Color(0,255,0));
TEXTO2.setBackground(new Color(0,255,0));
TEXTO3.setBackground(new Color(0,255,0));
TEXTO4.setBackground(new Color(0,255,0));
}
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
 int num_estatus=COMBO2.getSelectedIndex();
    String estatus="",permisos="";
         int num_permisos=COMBO1.getSelectedIndex();
         String nombre=TEXTO1.getText().trim();
         String correo=TEXTO2.getText().trim();
         String telefono=TEXTO3.getText().trim();
         String username=TEXTO4.getText().trim();
         if(nombre.equals("")){
             TEXTO1.setBackground(new Color(255,0,0));
         campos();
         }
         if(correo.equals("")){
             TEXTO2.setBackground(new Color(255,0,0));
         campos();
         }
         if(telefono.equals("")){
         TEXTO3.setBackground(new Color(255,0,0));
         campos();
         }
         if(username.equals("")){
TEXTO4.setBackground(new Color(255,0,0));
         campos();
         }
         if(!nombre.equals("") && !correo.equals("") && !telefono.equals("") && !username.equals("")){
         try{
 Connection cn1=Conexion.conectar();
 String query1="select username from usuarios where username='"+username+"'and not id_usuario = '"+ID+"'";
 PreparedStatement pst1=cn1.prepareStatement(query1);
 ResultSet rs=pst1.executeQuery();
         if(rs.next()){
               TEXTO4.setBackground(new Color(255,0,0));
             JOptionPane.showMessageDialog(null,"El nombre de usuario "+username+" no esta disponible");
             cn1.close();
 }else{
             cn1.close();
             try{
                 
             Connection cn=Conexion.conectar();
    String query="update usuarios set nombre_usuario=?, email=?, telefono=?, username=?, tipo_nivel=?, estatus=? where id_usuario='"+ID+"'";
    PreparedStatement pst=cn.prepareStatement(query);
    pst.setString(1,nombre);
    pst.setString(2,correo);
    pst.setString(3,telefono);
    pst.setString(4,username);
    
    if(num_permisos==0){
    permisos="Administrador";
    }
    else if(num_permisos==1){
        permisos="Capturista";
    }
    else if(num_permisos==2){
        permisos="Tecnico";
    }
    
    pst.setString(5,permisos);
   
    if(num_estatus==0){
    estatus="Activo";
    }
    else if(num_estatus==1){
        estatus="Inactivo";
    }
    pst.setString(6,estatus);
    pst.executeUpdate();
    exito();
    JOptionPane.showMessageDialog(null,"La modificacion se realizo con exito");
             }catch(Exception E){}
             }
 }catch(SQLException E){
    System.err.println("error"+E);
    JOptionPane.showMessageDialog(null,"error"+E);
    }
}
}
if(A.getSource()==BOTON2){
 Cambiodepassword C=new Cambiodepassword();
        C.setBounds(0,0,400,400);
        C.setResizable(false);
        C.setLocationRelativeTo(null);
        C.setVisible(true);
}
}
public static void main(String args[]){
InformacionUsuario I=new InformacionUsuario();
I.setBounds(0,0,600,600);
I.setLocationRelativeTo(null);
I.setVisible(true);
}    
}
