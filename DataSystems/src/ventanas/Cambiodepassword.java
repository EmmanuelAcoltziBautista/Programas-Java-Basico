package ventanas;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Cambiodepassword extends JFrame implements ActionListener{
  private JLabel label1,label2,label3,label4;
  private JButton BOTON1;
  private JPasswordField CONTRASENA1,CONTRASENA2;
  String usuario="";  
  int ID;
  public Cambiodepassword(){
       setLayout(null);
       
       InformacionUsuario I=new InformacionUsuario();
       usuario=I.usuario;
       ID=I.ID;
       setTitle("Cambio de password para "+usuario);
       
       label1=new JLabel("Cambio de password");
       label1.setFont(new Font("Andale Mono",1,20));
       label1.setForeground(new Color(255,255,255));
       label1.setBounds(100,0,300,60);
       add(label1);
       
       label2=new JLabel("Password:");
       label2.setForeground(new Color(255,255,255));
       label2.setBounds(10,80,200,30);
       add(label2);
       
       CONTRASENA1=new JPasswordField();
       CONTRASENA1.setForeground(new Color(255,255,255));
       CONTRASENA1.setBackground(new Color(155,155,255));
       CONTRASENA1.setBounds(10,130,200,30);
       add(CONTRASENA1);
       
       label3=new JLabel("Confirmar password:");
      label3.setForeground(new Color(255,255,255));
       label3.setBounds(10,180,200,30);
       add(label3);
   
  CONTRASENA2=new JPasswordField();
  CONTRASENA2.setForeground(new Color(255,255,255));
 CONTRASENA2.setBackground(new Color(155,155,255));
  CONTRASENA2.setBounds(10,230,200,30);
  add(CONTRASENA2);
  
  BOTON1=new JButton("Restaurar Password");
  BOTON1.setForeground(new Color(255,255,255));
  BOTON1.setBackground(new Color(155,155,255));
  BOTON1.setBounds(10,280,200,30);
  BOTON1.addActionListener(this);
  add(BOTON1);
       
  label4=new JLabel();
  label4.setBounds(0,0,400,400);
  add(label4);
  
  ImageIcon imagen=new ImageIcon("src/images/wallpaperPrincipal.jpg");
  Icon icono=new ImageIcon(imagen.getImage().getScaledInstance(label4.getWidth(),label4.getHeight(),Image.SCALE_DEFAULT));
  label4.setIcon(icono);
  repaint();
  
  setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
  }
   public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
    String CON=CONTRASENA1.getText();
    String CON2=CONTRASENA2.getText();
    if(CON.equals("") || CON2.equals("")){
CONTRASENA1.setBackground(new Color(255,0,0));
 CONTRASENA2.setBackground(new Color(255,0,0));
 JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
    }else{
    if(CON.equals(CON2)){
  try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("update usuarios set password=? where id_usuario='"+ID+"'");
    pst.setString(1,CON);
    pst.executeUpdate();
  CONTRASENA1.setBackground(new Color(0,255,0));
 CONTRASENA2.setBackground(new Color(0,255,0));
 JOptionPane.showMessageDialog(null,"La contrasena a sido restaurada");
  }catch(Exception E){}        
    }else{
 //CONTRASENA1.setBackground(new Color(255,0,0));
 CONTRASENA2.setBackground(new Color(255,0,0));
        JOptionPane.showMessageDialog(null,"Las contrasenas no coinciden");
    }
}
}
}
   
    public static void main(String args[]){
        Cambiodepassword C=new Cambiodepassword();
        C.setBounds(0,0,400,400);
        C.setResizable(false);
        C.setLocationRelativeTo(null);
        C.setVisible(true);
    }
}
