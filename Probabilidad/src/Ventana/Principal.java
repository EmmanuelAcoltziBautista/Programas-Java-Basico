/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ventana;

/**
 *
 * @author windows
 */
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Principal extends JFrame implements ActionListener{
   private JLabel label1;
   private JTextField TEXTO1;
   private JButton BOTON1,BOTON2,BOTON3;
    public Principal(){
   setLayout(null);
   setTitle("");
   setDefaultCloseOperation(EXIT_ON_CLOSE);

   
try{
String Qu="CREATE DATABASE PROBABILIDAD;USE PROBABILIDAD;CREATE TABLE PRO(ID MEDIUMINT AUTO_INCREMENT,NUMERO INT(11),PRIMARY KEY(ID));";
new ProcessBuilder("cmd","/c","cd../../xampp/mysql/bin & mysql -u root and "+Qu).inheritIO().start().waitFor();
}catch(Exception E){}
   
   label1=new JLabel("Ingresa datos");
   label1.setBounds(10,10,200,30);
   add(label1);
   
   TEXTO1=new JTextField();
   TEXTO1.setBounds(210,10,200,30);
   add(TEXTO1);
   
   BOTON1=new JButton("Subir");
   BOTON1.setBounds(10,80,200,30);
   BOTON1.addActionListener(this);
   add(BOTON1);
   
   BOTON2=new JButton("Obtener");
   BOTON2.setBounds(240,80,200,30);
   BOTON2.addActionListener(this);
   add(BOTON2);
   
    BOTON3=new JButton("Vaciar tabla");
   BOTON3.setBounds(240,130,200,30);
   BOTON3.addActionListener(this);
   add(BOTON3);
   
   }
    @Override
   public void actionPerformed(ActionEvent A){
   if(A.getSource()==BOTON1){
       try{
       /*
           CREATE DATABASE PROBABILIDAD;
           USE PROBABILIDAD;
           CREATE TABLE PRO(
           ID MEDIUMINT AUTO_INCREMENT,
           NUMERO INT(11),
           PRIMARY KEY(ID)
           );
           */
       Base B=new Base();
       String cone=B.CONEXION;
       String usu=B.usu;
       String contra=B.contra;
       Connection cn=DriverManager.getConnection(cone,usu,contra);
       PreparedStatement pst=cn.prepareStatement("INSERT INTO PRO VALUES (?,?);");
       pst.setInt(1,0);
       pst.setString(2,TEXTO1.getText().trim());
       pst.executeUpdate();
       limpiar();
       }catch(Exception E){}
   }
   if(A.getSource()==BOTON2){
       TABLA T=new TABLA();
       T.setBounds(0,0,500,500);
       T.setLocationRelativeTo(null);
       T.setVisible(true);
       this.setVisible(false);
   }
   if(A.getSource()==BOTON3){
try{
       Base B=new Base();
       String cone=B.CONEXION;
       String usu=B.usu;
       String contra=B.contra;
   Connection cn1=DriverManager.getConnection(cone,usu,contra);
   PreparedStatement pst=cn1.prepareStatement("DELETE FROM PRO;");
   pst.executeUpdate();
   
}catch(Exception E){}
   }
   }
   public void limpiar(){
   TEXTO1.setText("");
   }
    public static void main(String args[]){
    Principal P=new Principal();
    P.setBounds(0,0,700,500);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}
