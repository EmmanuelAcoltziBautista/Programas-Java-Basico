package Ventana;
import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
public class Interfaz extends JFrame implements ActionListener{
 private JTextField TEXTO1;
private JScrollPane DESPLAZAR;
private JTextArea AREA;
private JLabel label1;
private JButton BOTON1;
   int Aleatorio=0;
String NUMIDS="";
int NUMID;
static String conversacion="";
public Interfaz(){
  setLayout(null);
  setDefaultCloseOperation(EXIT_ON_CLOSE);
  setTitle("EVA");
  
  //LABEL
  
  label1=new JLabel("EVA");
  label1.setFont(new Font("Andale Mono",1,20));
  label1.setBounds(100,10,200,30);
  add(label1);
  
  AREA=new JTextArea();
  AREA.setEditable(false);
  AREA.setFont(new Font("Andale Mono",1,15));
  DESPLAZAR=new JScrollPane(AREA);
  DESPLAZAR.setBounds(10,60,400,400);
   add(DESPLAZAR);
  
   TEXTO1=new JTextField();
   TEXTO1.setFont(new Font("Andale Mono",1,15));
   TEXTO1.setBounds(10,490,300,30);
   add(TEXTO1);
   
   BOTON1=new JButton("");
  BOTON1.setBounds(310,490,200,30);
  BOTON1.addActionListener(this);
   add(BOTON1);
  
   
            try{
      String con;
      String usu;
      String pas;
          Base B=new Base();
      con=B.CONEXION;
      usu=B.usuario;
      pas=B.contrasena1;
     Connection cn=DriverManager.getConnection(con,usu,pas);
     PreparedStatement pst=cn.prepareStatement("SELECT COL1 FROM DATOS WHERE ID=?");
     pst.setInt(1, 1);
      ResultSet rs=pst.executeQuery();
      if(rs.next()){
         conversacion=rs.getString("COL1");
         AREA.setText(conversacion);
      }
          }catch(Exception E){
          System.out.println(""+E);
          }
   
   
   
  }
    @Override
  public void actionPerformed(ActionEvent A){
      if(A.getSource()==BOTON1){
     String CLAVE=TEXTO1.getText().trim();
          try{
      String con;
      String usu;
      String pas;
          Base B=new Base();
      con=B.CONEXION;
      usu=B.usuario;
      pas=B.contrasena1;
     Connection cn=DriverManager.getConnection(con,usu,pas);
     PreparedStatement pst=cn.prepareStatement("SELECT ID FROM DATOS WHERE COL1='"+CLAVE+"' or COL2='"+CLAVE+"' or COL3='"+CLAVE+"' or COL4='"+CLAVE+"'");
      //pst.setString(1,CLAVE);
     /*  pst.setString(2,CLAVE);
       pst.setString(3,CLAVE);
        pst.setString(4,CLAVE);
     */ ResultSet rs=pst.executeQuery();
      if(rs.next()){
          NUMIDS=rs.getString("ID");
          Busqueda();
      }else{
         NoBusqueda();
      
      }

          }catch(Exception E){
          System.out.println("En los primeros select"+E);
          }
      }
    }
  public void NoBusqueda(){
       try{
        Base B=new Base();
      conversacion=conversacion+"\n\n Lo siento aun no puedo procesar esa pregunta :(";
      AREA.setText(conversacion);
      Connection CN12=DriverManager.getConnection(B.CONEXION,B.usuario,B.contrasena1);
      PreparedStatement pst12=CN12.prepareStatement("INSERT INTO INSERTADOS VALUES(?,?)");
      pst12.setInt(1, 0);
      pst12.setString(2,TEXTO1.getText().trim());
      pst12.executeUpdate();
          }catch(Exception E){
          System.out.println("Error en la informacion");
          }
  }
  public void Busqueda(){
  
      Aleatorios A=new Aleatorios();
   
      Aleatorio=A.Ale()+1;
      System.out.println(Aleatorio);
              NUMID=Integer.parseInt(NUMIDS);
 if(Aleatorio==1){
   try{
          Base BA=new Base();
  Connection cn1=DriverManager.getConnection(BA.CONEXION,BA.usuario,BA.contrasena1);
     PreparedStatement pst=cn1.prepareStatement("SELECT COL1 FROM DATOS WHERE ID=?");
 pst.setInt(1,NUMID);
 ResultSet rs=pst.executeQuery();
 if(rs.next()){
 conversacion=conversacion+"\n\n"+rs.getString("COL1");
 AREA.setText(conversacion);
 }
   }catch(Exception E){System.err.println("En la primera"+E);}
 
 }else if(Aleatorio==2){
   try{
          Base BA=new Base();
          
  Connection cn1=DriverManager.getConnection(BA.CONEXION,BA.usuario,BA.contrasena1);
     PreparedStatement pst=cn1.prepareStatement("SELECT COL2 FROM DATOS WHERE ID=?");
 pst.setInt(1,NUMID);
 ResultSet rs=pst.executeQuery();
 if(rs.next()){
 conversacion=conversacion+"\n\n"+rs.getString("COL2");
 AREA.setText(conversacion);
 }
   }catch(Exception E){System.out.println("En la segunda");}
 }
 else if(Aleatorio==3){
   try{
          Base BA=new Base();
          
  Connection cn1=DriverManager.getConnection(BA.CONEXION,BA.usuario,BA.contrasena1);
     PreparedStatement pst=cn1.prepareStatement("SELECT COL3 FROM DATOS WHERE ID=?");
 pst.setInt(1,NUMID);
 ResultSet rs=pst.executeQuery();
 if(rs.next()){
 conversacion=conversacion+"\n\n"+rs.getString("COL3");
 AREA.setText(conversacion);
 }
   }catch(Exception E){System.out.println("En la tercera");}
 }
 else if(Aleatorio==4){
   try{
          Base BA=new Base();
          
  Connection cn1=DriverManager.getConnection(BA.CONEXION,BA.usuario,BA.contrasena1);
     PreparedStatement pst=cn1.prepareStatement("SELECT COL4 FROM DATOS WHERE ID=?");
 pst.setInt(1,NUMID);
 ResultSet rs=pst.executeQuery();
 if(rs.next()){
 conversacion=conversacion+"\n\n"+rs.getString("COL4");
 AREA.setText(conversacion);
 }
   }catch(Exception E){System.out.println("En la cuarta");}
 }
 
  
  }
public void Limpiar(){
TEXTO1.setText("");
}  
  public static void main(String args[]){
    Interfaz I=new Interfaz();
    I.setBounds(0,0,500,600);
    I.setLocationRelativeTo(null);
    I.setVisible(true);
    }
}
