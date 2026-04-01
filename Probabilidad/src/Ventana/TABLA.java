package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
public class TABLA extends JFrame implements ActionListener{
   private JTable TABLA;
   DefaultTableModel model=new DefaultTableModel();
   String Co;
   String u;
   private JButton BOTON1,BOTON2;
   private JScrollPane DESPLAZAR;
   String p;
   public TABLA(){
   setLayout(null);
   setDefaultCloseOperation(EXIT_ON_CLOSE);
   
   TABLA=new JTable();
   DESPLAZAR=new JScrollPane(TABLA);
   DESPLAZAR.setBounds(10,10,300,300);
   add(DESPLAZAR);
   
   Base B=new Base();
   Co=B.CONEXION;
   p=B.contra;
   u=B.usu;
   
   BOTON1=new JButton("Regresar");
   BOTON1.setBounds(10,350,200,30);
   BOTON1.addActionListener(this);
   add(BOTON1);
   
   BOTON2=new JButton("PDF");
   BOTON2.setBounds(230,350,200,30);
   BOTON2.addActionListener(this);
   add(BOTON2);
   
   
   try{
       
   Connection cn=DriverManager.getConnection(Co,u,p);
   PreparedStatement pst=cn.prepareStatement("SELECT NUMERO FROM PRO ORDER BY NUMERO ASC;");
   ResultSet rs=pst.executeQuery();
   
   TABLA=new JTable(model);
   DESPLAZAR.setViewportView(TABLA);
   model.addColumn("Numero");
   while(rs.next()){
   Object[] fila=new Object[1];
   for(int i=0;i<1;i++){
   fila[i]=rs.getObject(i+1);
   }
   model.addRow(fila);
   }
   cn.close();
   }catch(Exception E){
  System.err.print(""+E);
   }
   
   }
    @Override
   public void actionPerformed(ActionEvent A){
   if(A.getSource()==BOTON1){
       Principal P=new Principal();
       P.setBounds(0,0,700,500);
       P.setVisible(true);
       P.setLocationRelativeTo(null);
       this.setVisible(false);
   }
   if(A.getSource()==BOTON2){
       Documento D=new Documento();
       D.LISTA();
       
    }
   }
    public static void main(String args[]){
    TABLA T=new TABLA();
    T.setBounds(0,0,500,500);
    T.setLocationRelativeTo(null);
    T.setVisible(true);
    }
}
