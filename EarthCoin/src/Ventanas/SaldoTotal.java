package Ventanas;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import javax.swing.JTable;
import java.awt.event.*;
import java.sql.*;
public class SaldoTotal extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5;
    private JButton BOTON1;
    private JScrollPane DESPLAZAR;
    private JTable TABLA;

    DefaultTableModel modelo=new DefaultTableModel();
        
//int Secion;
    public SaldoTotal(){

        setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
        setLayout(null);
    setTitle("");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    label1=new JLabel("Saldo total");
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    label2=new JLabel("De quien obtuviste");
    label2.setForeground(new Color(255,255,255));
    label2.setBounds(20,80,200,30);
    add(label2);
    
    TABLA=new JTable();
    DESPLAZAR=new JScrollPane(TABLA);
    DESPLAZAR.setBounds(20,130,400,300);
    add(DESPLAZAR);
    
   
    label3=new JLabel();
    label3.setForeground(new Color(255,255,255));
    label3.setFont(new Font("Andale Mono",1,20));
    label3.setBounds(20,450,300,30);
    add(label3);
    
     BOTON1=new JButton("Regresar");
     BOTON1.setFont(new Font("Andale Mono",1,20));
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setBounds(20,480,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    
    label4=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(50,530,300,30);
    add(label4);
    
    
    //Fondo
    
    
    label5=new JLabel();
    label5.setBounds(0,0,500,600);
    add(label5);
    
    ImageIcon im=new ImageIcon("src/ventanas/2.png");
    Icon i=new ImageIcon(im.getImage().getScaledInstance(label5.getWidth(), label5.getHeight(), Image.SCALE_DEFAULT));
    label5.setIcon(i);
    

    
    //Obtenemos el numero de cuenta
    
    IniciarSecion inicio=new IniciarSecion();
    int Secion=inicio.numero;
    
    Conexion conex=new Conexion();
    String conexion=conex.conexion;
    String usuarioconexion=conex.usuario;
    String contrasenaconexion=conex.contrasena;
    
    try{
//    JOptionPane.showMessageDialog(null, Secion+"");
        
        Connection cn1=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
    
    //Preguntamos de quien recibio 
    
    PreparedStatement pst=cn1.prepareStatement("select DE,SALDO from SALDOENVIADO where Para="+Secion+"");
    ResultSet rs=pst.executeQuery();

    //Modificamos la tabla

    TABLA=new JTable(modelo);
    DESPLAZAR.setViewportView(TABLA);
    modelo.addColumn("De");
    modelo.addColumn("Cantidad");

    //insertamos en las columnas la informacion de quien recibimos

    while(rs.next()){
        Object[] fila=new Object[2];
        for(int i1=0; i1<2; i1++){
        fila[i1]=rs.getObject(i1+1);
        }
        modelo.addRow(fila);
    }
    }catch(Exception E){}
    
    
    //imprimimos con el label3 nuestro saldo total
    
    try{
        Connection cn=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
        
        PreparedStatement pst=cn.prepareStatement("select SALDO from SALDOTOTAL where PARA='"+Secion+"'");
        ResultSet rs=pst.executeQuery();
        if(rs.next()){
        label3.setText("Saldo total: $"+rs.getInt("SALDO"));
        }
    }catch(Exception E){}
    
    
    
   
    
}
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
        Menu M=new Menu();
        M.setBounds(0,0,500,500);
        M.setLocationRelativeTo(null);
        M.setVisible(true);
        M.setResizable(false);
        this.setVisible(false);
        }
    }
 public static void main(String args[]){
     SaldoTotal S=new SaldoTotal();
     S.setBounds(0,0,500,600);
     S.setLocationRelativeTo(null);
     S.setVisible(true);
     S.setResizable(false);
 }   
}