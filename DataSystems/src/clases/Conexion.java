package clases;
import java.sql.*;
import javax.swing.*;
public class Conexion extends JFrame{
    //conexion local
    
    public static Connection conectar(){
    try{
 
        /*/LOcal
              Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/bd_ds","root","");
 */
        String usuario="jdbc:mysql://sql5.freemysqlhosting.net/sql5512733";
        Connection cn=DriverManager.getConnection(usuario,"sql5512733","11jP1E8qww");
        
    return cn;
    }catch(SQLException E){
     JOptionPane.showMessageDialog(null,"Error  "+E);
    }
    return (null);
    }
}
