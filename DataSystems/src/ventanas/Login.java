package ventanas;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import clases.Conexion;
public class Login extends JFrame implements ActionListener{
   public static String user="";
   String pass="";
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9,label10;
   private JButton BOTON1;
   private JPasswordField CONTRASENA;
   private JTextField TEXTO1,TEXTO2;
    public Login(){
        setLayout(null);
        setTitle("Acceso al sistema");
  setDefaultCloseOperation(EXIT_ON_CLOSE);
 
  //icono
 
  label2=new JLabel();
 label2.setBounds(50,0,300,250);
 add(label2);
  
 ImageIcon imagen=new ImageIcon("src/images/DS.png");
 Icon i=new ImageIcon(imagen.getImage().getScaledInstance(label2.getWidth(),label2.getHeight(),Image.SCALE_DEFAULT));
 label2.setIcon(i);
 this.repaint();
 
TEXTO1=new JTextField();
TEXTO1.setHorizontalAlignment(JTextField.CENTER);
TEXTO1.setBackground(new Color(155,155,255));
TEXTO1.setBounds(70,280,200,30);
TEXTO1.setFont(new Font("Andale Mono",1,15));
TEXTO1.setForeground(new Color(255,255,255));
add(TEXTO1);

CONTRASENA=new JPasswordField();
CONTRASENA.setHorizontalAlignment(JPasswordField.CENTER);
CONTRASENA.setFont(new Font("Andale Mono",1,15));
CONTRASENA.setBackground(new Color(155,155,255));
CONTRASENA.setForeground(new Color(255,255,255));
CONTRASENA.setBounds(70,340,200,30);
add(CONTRASENA);


BOTON1=new JButton("Acceder");
BOTON1.setFont(new Font("Andale Mono",1,15));
BOTON1.setForeground(new Color(255,255,255));
BOTON1.setBackground(new Color(155,155,255));
BOTON1.setBorderPainted(false);
BOTON1.setBounds(70,400,200,30);
BOTON1.addActionListener(this);
add(BOTON1);

label3=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
label3.setBounds(70,460,300,60);
add(label3);

 
//icono
	setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());

        //fondo de pantalla
   label1=new JLabel();
  label1.setBounds(0,0,400,550);
  add(label1);
  
  ImageIcon fondo=new ImageIcon("src/images/wallpaperPrincipal.jpg");
 Icon icono=new ImageIcon(fondo.getImage().getScaledInstance(label1.getWidth(), label1.getHeight(), Image.SCALE_DEFAULT));
 label1.setIcon(icono);
 this.repaint();
        
        
    }

    @Override
   public void actionPerformed(ActionEvent A){
   try{
   if(A.getSource()==BOTON1){
       user=TEXTO1.getText().trim();
       pass=CONTRASENA.getText().trim();
       if(!user.equals("") || !pass.equals("")){
       try{
       Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select tipo_nivel,estatus from usuarios where username='"+user+"' and password='"+pass+"'");
   ResultSet rs=pst.executeQuery();
   if(rs.next()){
       String tipo_nivel=rs.getString("tipo_nivel");
       String estatus=rs.getString("estatus");
       if(tipo_nivel.equals("Administrador") && estatus.equalsIgnoreCase("Activo")){
           dispose();
       //    new Administrador().setVisible(true);
           
           Administrador G=new Administrador();
           G.setBounds(0,0,650,520);
           G.setVisible(true);
           G.setLocationRelativeTo(null);
           G.setResizable(false);
           
}
       else if(tipo_nivel.equals("Capturista") && estatus.equalsIgnoreCase("Activo")){
           dispose();
//           new Tecnico().setVisible(true);
  Capturista C=new Capturista();
  C.setBounds(0,0,600,330);
  C.setResizable(false);
  C.setLocationRelativeTo(null);
  C.setVisible(true);
       }
       else if(tipo_nivel.equals("Tecnico") && estatus.equalsIgnoreCase("Activo")){
           dispose();
//           new Capturista().setVisible(true);

Tecnico T=new Tecnico();
T.setBounds(0,0,600,400);
T.setVisible(true);
T.setLocationRelativeTo(null);
        T.setResizable(false);

       }
   }else{
   JOptionPane.showMessageDialog(null,"Datos de acceso incorrectos");
   TEXTO1.setText("");
   CONTRASENA.setText("");
   }
       }catch(SQLException E){
          System.err.println("Error en el boton acceder"+E);
          JOptionPane.showMessageDialog(null,"Error al iniciar secion contacte al administrador");
       }
       }else{
       JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
       }
   }
   }catch(Exception E){
   
   }
   }
   public static void main(String args[]){
   Login L=new Login();
   L.setBounds(0,0,400,550);
   L.setVisible(true);
   L.setLocationRelativeTo(null);
   L.setResizable(false);
   }  
}