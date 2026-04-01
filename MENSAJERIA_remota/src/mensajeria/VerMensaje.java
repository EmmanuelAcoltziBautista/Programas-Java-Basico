package mensajeria;
import clases.Conexiones;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;
public class VerMensaje extends JFrame{
    private JLabel label1;
    private JTextArea AREA;
    private JScrollPane DESPLAZAR;
    int transmisor;
    int id_usuario;
    public VerMensaje(){
    setLayout(null);
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Mensaje");
    
    label1=new JLabel("Mensaje");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    AREA=new JTextArea();
    DESPLAZAR=new JScrollPane(AREA);
    DESPLAZAR.setBounds(10,80,300,300);
    add(DESPLAZAR);
    
    RecibirMensaje R=new RecibirMensaje();
    transmisor=R.emisor;
    
    Secion S=new Secion();
    id_usuario=S.id;
    try{
    Connection cn=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
    PreparedStatement pst=cn.prepareStatement("select MENSAJE from MENSAJE where id_transmisor='"+transmisor+"' and id_receptor='"+id_usuario+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        AREA.setText(rs.getString("MENSAJE"));
    }
    }catch(SQLException E){}
    
    }/*
    @Override
    public void actionPeformed(ActionEvent A){
    }*/
    public static void main(String args[]){
        VerMensaje V=new VerMensaje();
        V.setBounds(0,0,500,500);
        V.setVisible(true);
        V.setLocationRelativeTo(null);
    }
}
