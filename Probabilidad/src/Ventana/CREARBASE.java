/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ventana;
import java.sql.*;

/**
 *
 * @author windows
 */
public class CREARBASE {
public static void main(String args[]){
try{
      String Qu="CREATE DATABASE PROBABILIDAD; USE PROBABILIDAD; CREATE TABLE PRO(ID MEDIUMINT AUTO_INCREMENT, NUMERO INT(11), PRIMARY KEY(ID)  );         ";

String Quq="";
Quq="cd../../xampp/mysql/bin &" +
"mysql -u root" +
"          CREATE DATABASE PROBABILIDAD;" +
"           USE PROBABILIDAD;" +
"           CREATE TABLE PRO(" +
"           ID MEDIUMINT AUTO_INCREMENT," +
"           NUMERO INT(11)," +
"           PRIMARY KEY(ID)" +
"           );";

new ProcessBuilder("cmd","/c",Quq).inheritIO().start().waitFor();
}catch(Exception E){
System.err.println(E);
}
}
}
