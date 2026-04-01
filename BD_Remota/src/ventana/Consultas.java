package ventana;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Consultas extends JFrame implements ActionListener{
   private JLabel label1,label2,label3;
private JButton BOTON1;
private JTextField TEXTO1,TEXTO2,TEXTO3;
   public Consultas(){
       setLayout(null);
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       setTitle("Consulta");
       
       label1=new JLabel("Buscar: ");
       label1.setBounds(10,0,100,60);
       add(label1);
       
       TEXTO1=new JTextField();
       TEXTO1.setBounds(100,10,200,30);
       add(TEXTO1);
       
       BOTON1=new JButton("Buscar");
       BOTON1.setBounds(10,80,100,30);
       BOTON1.addActionListener(this);
       add(BOTON1);
       
       label2=new JLabel("Nombre");
       label2.setBounds(10,130,100,60);
       add(label2);
       
       TEXTO2=new JTextField();
       TEXTO2.setBounds(100,140,200,30);
       add(TEXTO2);
       
       label3=new JLabel("Grupo");
       label3.setBounds(10,210,100,60);
       add(label3);
       
       TEXTO3=new JTextField();
       TEXTO3.setBounds(100,220,200,30);
       add(TEXTO3);
       
   }
   public void actionPerformed(ActionEvent A){
       try{
   if(A.getSource()==BOTON1){
       String url="jdbc:mysql://sql5.freemysqlhosting.net/sql5508357";
       String usuario="sql5508357";
       String contrasena="cThxcDQNE2";
   Connection cn=DriverManager.getConnection(url,usuario,contrasena);
  PreparedStatement pst=cn.prepareStatement("select * from alumnos where ID=?");
  pst.setString(1,TEXTO1.getText().trim());
  
  ResultSet rs=pst.executeQuery();
  if(rs.next()){
  TEXTO2.setText(rs.getString("Nombre"));
  TEXTO3.setText(rs.getString("Grupo"));
  }else{
  JOptionPane.showMessageDialog(null,"Alumno no encontrado");
  }
  
  
   }
       }catch(HeadlessException | SQLException E){
       JOptionPane.showMessageDialog(null,""+E);
       }
   }
    public static void main(String args[]){
        Consultas C=new Consultas();
        C.setBounds(0,0,500,500);
        C.setVisible(true);
        C.setLocationRelativeTo(null);
    }
}
