package Ventana;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class INSERTAR extends JFrame implements ActionListener{
   private JLabel label1;
   private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4;
   private JButton BOTON1;
   public INSERTAR(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    label1=new JLabel("Clave");
    label1.setBounds(10,10,200,30);
    add(label1);
    
    TEXTO1=new JTextField();
    TEXTO1.setBounds(50,10,200,30);
    add(TEXTO1);
  
    TEXTO2=new JTextField();
    TEXTO2.setBounds(50,60,200,30);
    add(TEXTO2);
  
    TEXTO3=new JTextField();
    TEXTO3.setBounds(50,110,200,30);
    add(TEXTO3);
 
    TEXTO4=new JTextField();
    TEXTO4.setBounds(50,160,200,30);
    add(TEXTO4);
 

            
            BOTON1=new JButton("Subir");
            BOTON1.setBounds(10,300,200,30);
            BOTON1.addActionListener(this);
            add(BOTON1);
            
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
        String CLAVE1=TEXTO1.getText().trim();
        String CLAVE2=TEXTO2.getText().trim();
        String CLAVE3=TEXTO3.getText().trim();
        String CLAVE4=TEXTO4.getText().trim();
    
//        String RESPUESTA=AREA.getText().trim();
        try{
            Base b=new Base();
     
        Connection cn=DriverManager.getConnection(b.CONEXION,b.usuario,b.contrasena1);
        PreparedStatement pst=cn.prepareStatement("INSERT INTO DATOS VALUES(?,?,?,?,?)");
        pst.setInt(1,0);
        pst.setString(2,CLAVE1);
        pst.setString(3,CLAVE2);
        pst.setString(4,CLAVE3);
        pst.setString(5,CLAVE4);
        
        pst.executeUpdate();
        LIMPIAR();
        }catch(SQLException E){
        System.err.println("error"+E);
        }
        
    }
    }
    public void LIMPIAR(){
    TEXTO1.setText("");
    TEXTO2.setText("");
    TEXTO3.setText("");
    TEXTO4.setText("");
//    AREA.setText("");
    JOptionPane.showMessageDialog(null,"Listo");
    
    }
    public static void main(String args[]){
    INSERTAR I=new INSERTAR();
    I.setLocationRelativeTo(null);
    I.setBounds(0,0,500,500);
    I.setVisible(true);
    }
}
