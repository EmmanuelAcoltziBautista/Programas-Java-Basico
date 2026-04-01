package ventana;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;
public class Alumno extends JFrame implements ActionListener{
   private JLabel label1,label2,label3,label4;
   private JButton BOTON1,BOTON2;
   private JTextField TEXTO1,TEXTO2;
   private JMenuBar BAR;
   private JMenu MENU1,MENU2,MENU3;
   private JMenuItem item1,item2,item3,item4;
   public Alumno(){
        setLayout(null);
        setTitle("Alumno");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
  
        setIconImage(new ImageIcon(getClass().getResource("im2.png")).getImage());
        
         BAR=new JMenuBar();
 BAR.setFont(new Font("Andale Mono",1,15));
 BAR.setForeground(new Color(255,255,255));
 BAR.setBackground(new Color(0,150,0));
 setJMenuBar(BAR);
 
 MENU1=new JMenu("OPCIONES");
 MENU1.setFont(new Font("Andale Mono",1,13));
 MENU1.setForeground(new Color(255,255,255));
 BAR.add(MENU1);
 
 MENU2=new JMenu("ACERCA DE");
 MENU2.setFont(new Font("Andale Mono",1,13));
 MENU2.setForeground(new Color(255,255,255));
 BAR.add(MENU2);
 
 MENU3=new JMenu("FUNCION");
 MENU3.setFont(new Font("Andale Mono",1,13));
 MENU3.setForeground(new Color(255,255,255));
// BAR.add(MENU3);
 
 item3=new JMenuItem("Programa");
 item3.setBackground(new Color(255,255,255));
 item3.setForeground(new Color(255,0,0));
 item3.addActionListener(this);
 MENU3.add(item3);
 
 item1=new JMenuItem("CERRAR");
 item1.addActionListener(this);
 item1.setForeground(new Color(255,0,0));
 item1.setBackground(new Color(255,255,255));
 MENU1.add(item1);
 
 item2=new JMenuItem("EL PROGRAMA");
 item2.setBackground(new Color(255,255,255));
 item2.setForeground(new Color(255,0,0));
 item2.addActionListener(this);
 MENU2.add(item2);
 
 item4=new JMenuItem("EL CREADOR");
 item4.setBackground(new Color(255,255,255));
 item4.setForeground(new Color(255,0,0));
 item4.addActionListener(this);
 MENU2.add(item4);
 
        
        getContentPane().setBackground(new Color(0,150,0));
        
        label3=new JLabel("Alumno");
        label3.setFont(new Font("Andale Mono",1,30));
       label3.setForeground(new Color(255,255,255));
        label3.setBounds(100,0,200,60);
        add(label3);
        
  //nombre
        
   label1=new JLabel("Ingresa tu numero de lista");
   label1.setBounds(10,80,200,60);
   label1.setFont(new Font("Andale Mono",1,15));
   label1.setForeground(new Color(255,255,255));
  add(label1);
  
  TEXTO1=new JTextField();
  TEXTO1.setHorizontalAlignment(JTextField.CENTER);
  TEXTO1.setForeground(new Color(0,190,0));
  TEXTO1.setBounds(260,90,200,30);
  TEXTO1.setFont(new Font("Andale Mono",1,15));
  add(TEXTO1);
  
  label2=new JLabel("Ingresa tu nombre completo");
  label2.setBounds(10,160,200,60);
  label2.setFont(new Font("Andale Mono",1,15));
  label2.setForeground(new Color(255,255,255));
  add(label2);
  
  TEXTO2=new JTextField();
  TEXTO2.setHorizontalAlignment(JTextField.CENTER);
  TEXTO2.setForeground(new Color(0,190,0));
  TEXTO2.setFont(new Font("Andale Mono",1,15));
  TEXTO2.setBounds(260,170,200,30);
  add(TEXTO2);
  
  BOTON1=new JButton("Presente");
  BOTON1.setFont(new Font("Andale Mono",1,20));
  BOTON1.setForeground(new Color(0,190,0));
  BOTON1.setBackground(new Color(255,255,255));
  BOTON1.setBounds(10,240,200,30);
  BOTON1.addActionListener(this);
  add(BOTON1);
  
  BOTON2=new JButton("Principal");
  BOTON2.setBounds(240,240,200,30);
  BOTON2.setFont(new Font("Andale Mono",1,20));
  BOTON2.setForeground(new Color(0,190,0));
  BOTON2.setBackground(new Color(255,255,255));
  BOTON2.addActionListener(this);
  add(BOTON2);
  
  label4=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
  label4.setForeground(new Color(255,255,255));
  label4.setBounds(100,290,300,30);
  add(label4);
  
      }
 
   @Override
    public void actionPerformed(ActionEvent A){
   
  if(A.getSource()==BOTON1){
       try{
           Conexion con=new Conexion();
           String root=con.conexion;
           String user=con.usuario;
           String pass=con.Contrasena;
          Connection cn=DriverManager.getConnection(root,user,pass);
   PreparedStatement pst=cn.prepareStatement("insert into lista values (?,?)");
   pst.setString(1,TEXTO1.getText().trim());
   pst.setString(2,TEXTO2.getText().trim());
   pst.executeUpdate();
   
   JOptionPane.showMessageDialog(null,"Listo has sido registrado");
  TEXTO1.setText("");
  TEXTO2.setText("");
     }catch(Exception E){
   JOptionPane.showMessageDialog(null,"Error !!"+E);
   }  
  }
    if(A.getSource()==BOTON2){
    Principal P=new Principal();
    P.setBounds(0,0,500,250);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    P.setResizable(false);
    this.setVisible(false);
   }
     if(A.getSource()==item3){
       JOptionPane.showMessageDialog(null,"Una vez que hayas dado click en obtener lista"+
               "\n se recomienda que despues des click en vaciar lista"+
               "\n una vez que despues se haya descargado el archivo PDF");
   }
   if(A.getSource()==item1){
       System.exit(0);
   }
   if(A.getSource()==item2){
       JOptionPane.showMessageDialog(null,"\n PASE DE LISTA VERSION 1.0"+
               "\n "+
               "\n   *    *   *"+
               "\n *ESOFT*"+
               "\n   *    *   *"+
               "\n"+
               "\n TODOS LOS DERECHOS RESERVADOS 2022");
   }
   if(A.getSource()==item4){
       JOptionPane.showMessageDialog(null,"EL CREADOR DEL PROGRAMA ES EMMANUEL ACOLTZI BAUTISTA TEL:2462141581");
   }
  }
public static void main(String args[]){
    Alumno A=new Alumno();
    A.setBounds(0,0,500,390);
    A.setVisible(true);
    A.setLocationRelativeTo(null);
}    
}