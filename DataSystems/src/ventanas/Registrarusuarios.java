package ventanas;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Registrarusuarios extends JFrame implements ActionListener{
   String user="";
   private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9;
   private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4;
   private JPasswordField CONTRASENA;
   private JButton BOTON1;
   private JComboBox COMBO;
   public Registrarusuarios(){
   setLayout(null);
   Administrador L=new Administrador();
   user=L.user;
   setTitle("Registrar nuevo usuario - Secion de "+user);
  
   label1=new JLabel("Registrar usuario");
   label1.setFont(new Font("Andale Mono",1,20));
   label1.setForeground(new Color(255,255,255));
   label1.setBounds(200,0,300,60);
   add(label1);
   
   label2=new JLabel("Nombre");
   label2.setFont(new Font("Andale Mono",1,12));
   label2.setForeground(new Color(255,255,255));
   label2.setBounds(10,80,300,30);
   add(label2);
   
   TEXTO1=new JTextField();
   TEXTO1.setHorizontalAlignment(TEXTO1.CENTER);
   TEXTO1.setFont(new Font("Andale Mono",1,12));
   TEXTO1.setForeground(new Color(255,255,255));
   TEXTO1.setBackground(new Color(155,155,255));
   TEXTO1.setBounds(10,130,200,30);
   add(TEXTO1);
   
   label3=new JLabel("em@il");
   label3.setFont(new Font("Andale Mono",1,12));
   label3.setForeground(new Color(255,255,255));
   label3.setBounds(10,180,300,30);
   add(label3);
   
   TEXTO2=new JTextField();
   TEXTO2.setHorizontalAlignment(TEXTO2.CENTER);
   TEXTO2.setForeground(new Color(255,255,255));
   TEXTO2.setFont(new Font("Andale Mono",1,12));
   TEXTO2.setBackground(new Color(155,155,255));
   TEXTO2.setBounds(10,230,200,30);
   add(TEXTO2);
   
   label4=new JLabel("Telefono");
   label4.setFont(new Font("Andale Mono",1,12));
   label4.setForeground(new Color(255,255,255));
   label4.setBounds(10,280,200,30);
   add(label4);
   
   TEXTO3=new JTextField();
   TEXTO3.setForeground(new Color(255,255,255));
 TEXTO3.setHorizontalAlignment(JTextField.CENTER);
   TEXTO3.setFont(new Font("Andale Mono",1,12));
   TEXTO3.setBackground(new Color(155,155,255));
   TEXTO3.setBounds(10,330,200,30);
   add(TEXTO3);
   
   label5=new JLabel("Permisos de:");
  label5.setForeground(new Color(255,255,255));
  label5.setFont(new Font("Andale Mono",1,12));
   label5.setBounds(10,380,200,30);
   add(label5);
   
   COMBO=new JComboBox();
   COMBO.addItem("Administrador");
   COMBO.addItem("Capturista");
   COMBO.addItem("Tecnico");
   COMBO.setBounds(10,430,200,30);
   add(COMBO);
   
   label6=new JLabel("Username");
   label6.setFont(new Font("Andale Mono",1,12));
   label6.setForeground(new Color(255,255,255));
   label6.setBounds(300,80,100,30);
   add(label6);
   
   TEXTO4=new JTextField();
   TEXTO4.setHorizontalAlignment(JTextField.CENTER);
   TEXTO4.setFont(new Font("Andale Mono",1,12));
   TEXTO4.setForeground(new Color(255,255,255));
   TEXTO4.setBackground(new Color(155,155,255));
   TEXTO4.setBounds(300,130,200,30);
   add(TEXTO4);
   
   label7=new JLabel("Password");
   label7.setFont(new Font("Andale Mono",1,12));
   label7.setForeground(new Color(255,255,255));
   label7.setBounds(300,180,200,30);
   add(label7);
   
   CONTRASENA=new JPasswordField();
   CONTRASENA.setHorizontalAlignment(JPasswordField.CENTER);
   CONTRASENA.setFont(new Font("Andale Mono",1,12));
   CONTRASENA.setBackground(new Color(155,155,255));
  CONTRASENA.setForeground(new Color(255,255,255));
   CONTRASENA.setBounds(300,230,200,30);
   add(CONTRASENA);
   
   ImageIcon a=new ImageIcon("src/images/add.png");
   BOTON1=new JButton(a);
   BOTON1.setBackground(new Color(240,240,240));
   BOTON1.setBorderPainted(false);
   BOTON1.setBounds(400,280,100,100);
   BOTON1.addActionListener(this);
   add(BOTON1);
   
   
   
   
   label8=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
   label8.setBounds(200,500,400,30);
   add(label8);
   
   label9=new JLabel();
   label9.setBounds(0,0,600,600);
   add(label9);
   
   setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
   
   ImageIcon fondo=new ImageIcon("src/images/wallpaperPrincipal.jpg");
   Icon i=new ImageIcon(fondo.getImage().getScaledInstance(label9.getWidth(),label9.getHeight(),Image.SCALE_DEFAULT));
   label9.setIcon(i);
   this.repaint();
 }
   @Override
   public void actionPerformed(ActionEvent A){
   
   if(A.getSource()==BOTON1){
   String nombre=TEXTO1.getText().trim();
   String correo=TEXTO2.getText().trim();
   String telefono=TEXTO3.getText().trim();
   String username=TEXTO4.getText().trim();
   String contrasena=CONTRASENA.getText().trim();
   int permisos=COMBO.getSelectedIndex();
 String per="";
   if(nombre.equals("")){
           TEXTO1.setBackground(new Color(255,0,0));
           JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
   }
   if(correo.equals("")){
       TEXTO2.setBackground(new Color(255,0,0));
       JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
   }
   if(telefono.equals("")){
       TEXTO3.setBackground(new Color(255,0,0));
      JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
   }
   if(username.equals("")){
       TEXTO4.setBackground(new Color(255,0,0));
       JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
   }
   if(contrasena.equals("")){
       CONTRASENA.setBackground(new Color(255,0,0));
       JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
   }
  int bandera=0;
   if(!nombre.equals("") && !correo.equals("") && !telefono.equals("") && !username.equals("") && !contrasena.equals("")){
   TEXTO1.setBackground(new Color(0,255,0));
   TEXTO2.setBackground(new Color(0,255,0));
     TEXTO3.setBackground(new Color(0,255,0));
     TEXTO4.setBackground(new Color(0,255,0));
     CONTRASENA.setBackground(new Color(0,255,0));
   bandera=1;
   }
   if(permisos==0){
          per="Administrador";
   }
   else if(permisos==1){
       per="Capturista";
   }
   else if(permisos==2){
  per="Tecnico";
  }
 
       try{
           Connection cn=Conexion.conectar();
           PreparedStatement pst=cn.prepareStatement("select username from usuarios where username='"+username+"'");
           ResultSet rs=pst.executeQuery();
           if(rs.next()){
           TEXTO4.setBackground(new Color(255,0,0));
           JOptionPane.showMessageDialog(null,"Error el usuario ya existe");
           cn.close();
          
           }else{
        cn.close();    
        try{
            if(bandera==1){
                   Connection cn2=Conexion.conectar();
       PreparedStatement pst2=cn2.prepareStatement("insert into usuarios values (?, ?, ?, ?, ?, ?, ?, ?, ?)");
           pst2.setString(1,"0");
           pst2.setString(2,nombre);
           pst2.setString(3,correo);
           pst2.setString(4,telefono);
           pst2.setString(5,username);
            pst2.setString(6,contrasena);
            pst2.setString(7,per);
            pst2.setString(8,"Activo");
            pst2.setString(9,user);
            pst2.executeUpdate();       
            cn2.close();

            Limpiar();
            JOptionPane.showMessageDialog(null,"Usuario registrado con exito");
            
            
        }
        }catch(SQLException E){
        System.err.println(E);
        }
       }
       }catch(SQLException E){
       JOptionPane.showMessageDialog(null,"Error al comparar el usuario contacte con el administrador");
       }
   }
   }
   
   public void Limpiar(){
   TEXTO1.setText("");
   TEXTO2.setText("");
   TEXTO3.setText("");
   TEXTO4.setText("");
   CONTRASENA.setText("");
   }
   
    public static void main(String args[]){
Registrarusuarios R=new Registrarusuarios();
R.setBounds(0,0,600,600);
R.setVisible(true);
R.setLocationRelativeTo(null);
    }
}