package clases;
import java.sql.*;
public class Conexiones {
    public static Connection conectar(){
 try{
        Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
 return cn;   
 }catch(SQLException E){
 System.err.println("en la base"+E);
        }
    return (null);
    }
}
