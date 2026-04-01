package VENTANA;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class ProbarPatron extends JFrame implements ActionListener{
    String contenedor="";
    String var="";
    String comparador="";
    private JButton BOTON1,BOTON2,BOTON3,BOTON4,BOTON5,BOTON6,BOTON7,BOTON8,BOTON9,BOTON10,BOTON11;
    public ProbarPatron(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    BOTON1=new JButton();
    BOTON1.setBounds(10,10,60,60);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton();
    BOTON2.setBounds(90,10,60,60);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    BOTON3=new JButton();
    BOTON3.setBounds(170,10,60,60);
    BOTON3.addActionListener(this);
    add(BOTON3);
    
    BOTON4=new JButton();
    BOTON4.setBounds(10,90,60,60);
    BOTON4.addActionListener(this);
    add(BOTON4);
    
    BOTON5=new JButton();
    BOTON5.setBounds(90,90,60,60);
    BOTON5.addActionListener(this);
    add(BOTON5);
    
    BOTON6=new JButton();
    BOTON6.setBounds(170,90,60,60);
    BOTON6.addActionListener(this);
    add(BOTON6);
    
    BOTON7=new JButton();
    BOTON7.setBounds(10,170,60,60);
    BOTON7.addActionListener(this);
    add(BOTON7);
    
    BOTON8=new JButton();
    BOTON8.setBounds(90,170,60,60);
    BOTON8.addActionListener(this);
    add(BOTON8);
    
    BOTON9=new JButton();
    BOTON9.setBounds(170,170,60,60);
    BOTON9.addActionListener(this);
    add(BOTON9);
            
    BOTON10=new JButton("Comprobar");
    BOTON10.setBounds(10,260,200,30);
    BOTON10.addActionListener(this);
    add(BOTON10);
    
    BOTON11=new JButton("Probar patron");
    BOTON11.setBounds(230,260,200,30);
    BOTON11.addActionListener(this);
    //add(BOTON11);
    
    setTitle("Probar patron");
    
    }
    
   @Override
    public void actionPerformed(ActionEvent A){
    contenedor+=var;
    if(A.getSource()==BOTON1){
        var="1";
        BOTON1.setEnabled(false);
    }
    if(A.getSource()==BOTON2){
    var="2";
    BOTON2.setEnabled(false);
    }
    if(A.getSource()==BOTON3){
    var="3";
    BOTON3.setEnabled(false);
    }
    if(A.getSource()==BOTON4){
    var="4";
     BOTON4.setEnabled(false);
    }
    if(A.getSource()==BOTON5){
    var="5";
     BOTON5.setEnabled(false);
    }
    if(A.getSource()==BOTON6){
    var="6";
     BOTON6.setEnabled(false);
    }
    if(A.getSource()==BOTON7){
    var="7";
     BOTON7.setEnabled(false);
    }
    if(A.getSource()==BOTON8){
    var="8";
     BOTON8.setEnabled(false);
    }
    if(A.getSource()==BOTON9){
    var="9";
     BOTON9.setEnabled(false);
    }
    if(A.getSource()==BOTON10){
       try{
       Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/PATRON","root","");
       String query="select patron from insertarpatron where patron='"+contenedor+"'";
       PreparedStatement pst=cn.prepareStatement(query);
       ResultSet rs=pst.executeQuery();
       if(rs.next()){
           comparador=rs.getString("patron");
       }
       //pst.executeQuery();
       
       //JOptionPane.showMessageDialog(null, "Se guardo el patron");
       
       }catch(Exception E){}
       if(comparador.equals(contenedor)){
              JOptionPane.showMessageDialog(null,"La contrasena es correcta");
              var="";
              contenedor="";
        BOTON1.setEnabled(true);
         BOTON2.setEnabled(true);
         BOTON3.setEnabled(true);
         BOTON4.setEnabled(true);
         BOTON5.setEnabled(true);
         BOTON6.setEnabled(true);
         BOTON7.setEnabled(true);
         BOTON8.setEnabled(true);
         BOTON9.setEnabled(true);
        } 
       else {
          JOptionPane.showMessageDialog(null,"La contrasena es incorrecta");
              var="";
              contenedor="";
         BOTON1.setEnabled(true);
         BOTON2.setEnabled(true);
         BOTON3.setEnabled(true);
         BOTON4.setEnabled(true);
         BOTON5.setEnabled(true);
         BOTON6.setEnabled(true);
         BOTON7.setEnabled(true);
         BOTON8.setEnabled(true);
         BOTON9.setEnabled(true);
        
        }
    }
    }
    public static void main(String args[]){
    ProbarPatron P=new ProbarPatron();
    P.setBounds(0,0,400,360);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}
