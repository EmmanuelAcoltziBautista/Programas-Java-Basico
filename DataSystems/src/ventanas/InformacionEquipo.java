package ventanas;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class InformacionEquipo extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9,label10,label11,label12;
    private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4,TEXTO5;
    private JComboBox COMBO1,COMBO2,COMBO3;
    private JTextArea AREA1,AREA2;
    private JButton BOTON1;
    int ID;
    int Id_equipo;
    String user="";
    public InformacionEquipo(){
    setLayout(null);
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    
    
    label1=new JLabel("Informacion de equipo");
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    label2=new JLabel("Nombre del cliente:");
    label2.setForeground(new Color(255,255,255));
    label2.setBounds(10,80,300,30);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setEditable(false);
    TEXTO1.setForeground(new Color(255,255,255));
    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setBounds(10,130,200,30);
    add(TEXTO1);
    
    label3=new JLabel("Tipo de equipo:");
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(10,180,200,30);
    add(label3);
    
    COMBO1=new JComboBox();
    COMBO1.addItem("Laptop");
    COMBO1.addItem("Dektop");
    COMBO1.addItem("Impresora");
    COMBO1.addItem("Multifuncional");
    COMBO1.setBounds(10,230,200,30);
    add(COMBO1);
   
    label4=new JLabel("Marca:");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(10,280,200,30);
    add(label4);
    
    COMBO2=new JComboBox();
    COMBO2.addItem("Acer");
    COMBO2.addItem("Alienware");
    COMBO2.addItem("Apple");
    COMBO2.addItem("Asus");
    COMBO2.addItem("Brother");
    COMBO2.addItem("Dell");
    COMBO2.addItem("HP");
    COMBO2.addItem("Lenovo");
    COMBO2.setBounds(10,330,200,30);
    add(COMBO2);

    label5=new JLabel("Modelo:");
    label5.setForeground(new Color(255,255,255));
    label5.setBounds(10,380,200,30);
    add(label5);
    
    TEXTO2=new JTextField();
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBounds(10,430,200,30);
    add(TEXTO2);
    
    label6=new JLabel("Numero de serie:");
    label6.setForeground(new Color(255,255,255));
    label6.setBounds(10,480,200,30);
    add(label6);
    
    TEXTO3=new JTextField();
    TEXTO3.setHorizontalAlignment(JTextField.CENTER);
    TEXTO3.setBackground(new Color(155,155,255));
    TEXTO3.setForeground(new Color(255,255,255));
    TEXTO3.setBounds(10,530,200,30);
    add(TEXTO3);
    
    label7=new JLabel("Ultima modificacion por:");
    label7.setForeground(new Color(255,255,255));
    label7.setBounds(10,580,200,30);
    add(label7);
    
    TEXTO4=new JTextField();
    TEXTO4.setEditable(false);
    TEXTO4.setForeground(new Color(255,255,255));
    TEXTO4.setHorizontalAlignment(JTextField.CENTER);
    TEXTO4.setBackground(new Color(155,155,255));
    TEXTO4.setBounds(10,630,200,30);
    add(TEXTO4);
    
    label8=new JLabel("Fecha de Ingreso");
    label8.setBounds(250,80,200,30);
    label8.setForeground(new Color(255,255,255));
    add(label8);
    
    TEXTO5=new JTextField();
    TEXTO5.setEditable(false);
    TEXTO5.setBackground(new Color(155,155,255));
    TEXTO5.setForeground(new Color(255,255,255));
    TEXTO5.setBounds(250,130,200,30);
    add(TEXTO5);
    
    label9=new JLabel("Estatus");
    label9.setForeground(new Color(255,255,255));
    label9.setBounds(500,80,100,30);
    add(label9);
    
    COMBO3=new JComboBox();
    COMBO3.addItem("Nuevo ingreso");
    COMBO3.addItem("No reparado");
    COMBO3.addItem("En revision");
    COMBO3.addItem("Reparado");
    COMBO3.addItem("Entregado");
    COMBO3.setBounds(500,130,150,30);
    add(COMBO3);
    
    label10=new JLabel("Daño reportado y observaciones");
    label10.setForeground(new Color(255,255,255));
    label10.setBounds(250,150,200,30);
    add(label10);
    
    AREA1=new JTextArea();
    AREA1.setBounds(250,190,300,200);
    add(AREA1);
    
    label11=new JLabel("Comentarios y actualizacion del tecnico");
    label11.setForeground(new Color(255,255,255));
    label11.setBounds(250,400,400,30);
    add(label11);
    
    AREA2=new JTextArea();
    AREA2.setBounds(250,430,300,200);
    add(AREA2);
    
    BOTON1=new JButton("Actualizar equipo");
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setBounds(250,640,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);    
    
    label12=new JLabel();
    label12.setBounds(0,0,690,720);
    add(label12);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label12.getWidth(),label12.getHeight(),Image.SCALE_DEFAULT));
    label12.setIcon(fondo);
    repaint();
    
    InformacionCliente infCli=new InformacionCliente();
    ID=infCli.ID;
    Id_equipo=infCli.id_equipo;

       Login l=new Login();
    user=l.user;
    
    try{
    Connection cn=Conexion.conectar();
    String query="select nombre_cliente from clientes where id_cliente='"+ID+"'";
    PreparedStatement pst=cn.prepareStatement(query);
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
    TEXTO1.setText(rs.getString("nombre_cliente"));
    setTitle("Informacion del cliente "+rs.getString("nombre_cliente")+" - Secion de "+user);
    }
    cn.close();
    }catch(SQLException E){}
    
    try{
    Connection cn2=Conexion.conectar();
    String query2="select * from equipos where id_equipo='"+Id_equipo+"'";
        PreparedStatement pst2=cn2.prepareStatement(query2);
        ResultSet rs2=pst2.executeQuery();
    if(rs2.next()){
        COMBO1.setSelectedItem(rs2.getString("tipo_equipo"));
        COMBO2.setSelectedItem(rs2.getString("marca"));
    TEXTO2.setText(rs2.getString("modelo"));
    TEXTO3.setText(rs2.getString("num_serie"));
    TEXTO4.setText(rs2.getString("ultima_modificacion"));
    TEXTO5.setText(rs2.getString("dia_ingreso")+" del "+rs2.getString("mes_ingreso")+" del "+rs2.getString("annio_ingreso"));
    COMBO3.setSelectedItem(rs2.getString("estatus"));
    AREA1.setText(rs2.getString("observaciones"));
    AREA2.setText(rs2.getString("comentarios_tecnicos"));
    }
    cn2.close();
    }catch(SQLException E){
    System.out.println(""+E);
    }

    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
       String modelo=TEXTO2.getText().trim();
String numserie=TEXTO3.getText().trim();
String observaciones=AREA1.getText();

int numeroequipo=COMBO1.getSelectedIndex();
String tipoequipo="";

int numeromarca=COMBO2.getSelectedIndex();
String marca="";

int numeroestatus=COMBO3.getSelectedIndex();
String estatus="";


       if(modelo.equals("")){
           TEXTO2.setBackground(new Color(255,0,0));
        }
       if(numserie.equals("")){
           TEXTO3.setBackground(new Color(255,0,0));
       }
       if(numserie.equals("") || modelo.equals("")){
       error();
       }
       if(observaciones.equals("")){
       AREA1.setText("Sin observaciones");
       observaciones="Sin observaciones";
       }
       if(!numserie.equals("") && !modelo.equals("")){}
       try{
       Connection cn3=Conexion.conectar();
       String query3="update equipos set tipo_equipo=?, marca=?,modelo=?, num_serie=?, ultima_modificacion=?, estatus=?,observaciones=? where id_equipo='"+Id_equipo+"'";
       PreparedStatement pst3=cn3.prepareStatement(query3);
      
       if(numeroequipo==0){
       tipoequipo="Laptop";
       }else if(numeroequipo==1){
       tipoequipo="Desktop";
       }else if(numeroequipo==2){
      tipoequipo="Impresora";
       }else if(numeroequipo==3){
       tipoequipo="Multifuncional";
       }
       
        pst3.setString(1,tipoequipo);
       
        if(numeromarca==0){
       marca="Acer";
       } else if(numeromarca==1){
       marca="Alienware";
       }       else if(numeromarca==2){
       marca="Apple";
       }else if(numeromarca==3){
       marca="Asus";
       }       else if(numeromarca==4){
       marca="Brother";
       }       else if(numeromarca==5){
       marca="Dell";
       }       else if(numeromarca==6){
           marca="HP";
       }       else if(numeromarca==7){
       marca="Lenovo";
       }
       
       pst3.setString(2,marca);
       pst3.setString(3,modelo);
       pst3.setString(4,numserie);
       pst3.setString(5,user);
       
       
       
       if(numeroestatus==0){
       estatus="Nuevo ingreso";
       }       else if(numeroestatus==1){
       estatus="No reparado";
       }else if(numeroestatus==2){
           estatus="En revision";
       }else if(numeroestatus==3){
           estatus="Reparado";
       }else if(numeroestatus==4){
       estatus="Entregado";
       }
       
        pst3.setString(6,estatus);
        pst3.setString(7,observaciones);
        pst3.executeUpdate();
      Limpiar();
       correcto();
       }catch(Exception E){}
    }
    }
    public void Limpiar(){
        TEXTO2.setText("");
        TEXTO3.setText("");
    }
    public void correcto(){
    TEXTO2.setBackground(new Color(0,255,0));
    TEXTO3.setBackground(new Color(0,255,0));
    JOptionPane.showMessageDialog(null,"La modificacion fue correcta");
    this.dispose();
    }
    public void error(){
    JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
    }
    public static void main(String args[]){
        InformacionEquipo I=new InformacionEquipo();
        I.setBounds(0,0,690,720);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
    }
}
