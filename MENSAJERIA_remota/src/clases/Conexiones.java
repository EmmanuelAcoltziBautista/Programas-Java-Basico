package clases;
import java.sql.*;
public class Conexiones {
    public static Connection conectar(){
 try{
        Connection cn=DriverManager.getConnection("jdbc:mysql://sql5.freemysqlhosting.net/sql5512733","sql5512733","11jP1E8qww");
 return cn;   
 }catch(SQLException E){
 System.err.println("en la base"+E);
        }
    return (null);
    }
}
