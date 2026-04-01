package mensajeria;
import java.sql.*;
import clases.Conexiones;

import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class RecibirMensaje extends JFrame implements ActionListener{
private JLabel label1,label2;
private JButton BOTON1;
private JTable tabla;
private JTextArea AREA;
private JScrollPane DESPLAZAR;
String MensajeDelEmisor="";
public static int emisor;
int ID;
    public RecibirMensaje(){
    setLayout(null);
    
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    Secion S=new Secion();
    ID=S.id;
    
    label1=new JLabel("Mensajes Recibidos");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    setTitle("Recibir Mensajes");
    
    label2=new JLabel();
    label2.setBounds(10,80,300,30);
    add(label2);
    
    DefaultTableModel model=new DefaultTableModel();
    
    tabla=new JTable();
    DESPLAZAR=new JScrollPane(tabla);
    DESPLAZAR.setBounds(10,130,450,300);
    add(DESPLAZAR);
    
    try{
    Connection c=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
    String q="select id_transmisor,MENSAJE from MENSAJE where id_receptor='"+ID+"'";
    PreparedStatement pst=c.prepareStatement(q);
    ResultSet r=pst.executeQuery();
  tabla=new JTable(model);
   DESPLAZAR.setViewportView(tabla);
   model.addColumn("De");
   model.addColumn("Mensaje");
    while(r.next()){
    
        //emisor=r.getInt("id_transmisor");
        //MensajeDelEmisor=r.getString("MENSAJE");

            
               Object[] fila=new Object[2];
        for(int i=0; i<2; i++){
            fila[i]=r.getObject(i+1);
        }
        model.addRow(fila);
   
        
     
     
        }
    c.close();
    }catch(SQLException E){}
 /*
    tabla.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent E){
        int fila_point=tabla.rowAtPoint(E.getPoint());
        int columna=0;
        if(fila_point>-1){
          emisor=(Integer)model.getValueAt(fila_point,columna);  
        
           VerMensaje V=new VerMensaje();
        V.setBounds(0,0,500,500);
        V.setVisible(true);
        V.setLocationRelativeTo(null);
          
        }
    }
    });
   */ 
    BOTON1=new JButton("Regresar");
    BOTON1.setBounds(10,460,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
         setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    
}
@Override
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
 Opciones O=new Opciones();
 O.setBounds(0,0,800,320);
 O.setVisible(true);
 O.setResizable(false);
 O.setLocationRelativeTo(null);
 this.setVisible(false);
}
}
public static void main(String args[]){
RecibirMensaje R=new RecibirMensaje();
R.setBounds(0,0,500,500);
R.setVisible(true);
R.setLocationRelativeTo(null);
}    
}