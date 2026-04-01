package ventanas;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import clases.Conexion;
import java.awt.*;
import java.util.Date;
import java.text.*;
public class RegistrarEquipo extends JFrame implements ActionListener{
private JLabel label1,label2,label3,label4,label5,label6,label7,label8,label9;
private JButton BOTON1;
private JScrollPane DESPLAZAR;
private JTextField TEXTO1,TEXTO2,TEXTO3;
private JComboBox COMBO1,COMBO2;
private JTextArea AREA;
int Idcliente_update;
String nombre="";
String user="";

public static String Dia(){
Date dia=new Date();
SimpleDateFormat formatodia=new SimpleDateFormat("dd");
return formatodia.format(dia);
}
public static String Mes(){
Date mes=new Date();
SimpleDateFormat formatomes=new SimpleDateFormat("MM");
return formatomes.format(mes);
}
public static String Annio(){
Date annio=new Date();
SimpleDateFormat formatoannio=new SimpleDateFormat("YYYY");
return formatoannio.format(annio);
}

public RegistrarEquipo(){
    setLayout(null);
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    
    
    Login L=new Login();
    user=L.user;
    
    label1=new JLabel("Registro de equipo");
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(150,0,300,60);
    add(label1);
    
    label2=new JLabel("Nombre del cliente:");
    label2.setForeground(new Color(255,255,255));
    label2.setBounds(10,80,300,30);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO1.setForeground(new Color(255,255,255));
    TEXTO1.setBounds(10,130,200,30);
    add(TEXTO1);
    
    label3=new JLabel("Tipo de equipo:");
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(10,180,300,30);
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
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO2.setBounds(10,430,200,30);
    add(TEXTO2);
    
    label6=new JLabel("Numero de serie:");
    label6.setForeground(new Color(255,255,255));
    label6.setBounds(10,480,400,30);
    add(label6);
    
    TEXTO3=new JTextField();
    TEXTO3.setForeground(new Color(255,255,255));
    TEXTO3.setBackground(new Color(155,155,255));
    TEXTO3.setHorizontalAlignment(JTextField.CENTER);
    TEXTO3.setBounds(10,530,200,30);
    add(TEXTO3);
    
    label7=new JLabel("Creado por Emmanuel Acoltzi Bautista");
    label7.setBounds(100,580,500,30);
    add(label7);
    
    label8=new JLabel("Daño reportado y obsevaciones");
    label8.setForeground(new Color(255,255,255));
    label8.setBounds(260,80,500,30);
    add(label8);
    
    AREA=new JTextArea();
    DESPLAZAR=new JScrollPane(AREA);
    DESPLAZAR.setBounds(260,130,300,300);
    add(DESPLAZAR);
    
    BOTON1=new JButton("Registrar equipo");
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBounds(260,450,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    GestionClientes ges=new GestionClientes();
    Idcliente_update=ges.idcliente_update;
    
    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select nombre_cliente from clientes where id_cliente='"+Idcliente_update+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
    nombre=rs.getString("nombre_cliente");
    TEXTO1.setText(nombre);
    setTitle("Registrar nuevo equipo para "+nombre);
    }
    cn.close();
    }catch(SQLException E){}
    
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    label9=new JLabel();
    label9.setBounds(0,0,590,650);
    add(label9);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label9.getWidth(),label9.getHeight(),Image.SCALE_DEFAULT));
    label9.setIcon(fondo);
    repaint();
}
@Override
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
    String modelo=TEXTO2.getText().trim();
    String num_serie=TEXTO3.getText().trim();
    String observaciones=AREA.getText().trim();
    String estatus="Nuevo ingreso";
    
    
    int numtipo=COMBO1.getSelectedIndex();
    String tipo="";
    
    int nummarca=COMBO2.getSelectedIndex();
    String marca="";
    
    if(modelo.equals("")){
        TEXTO2.setBackground(new Color(255,0,0));
    }
    if(num_serie.equals("")){
        TEXTO3.setBackground(new Color(255,0,0));
    }
    if(num_serie.equals("") || modelo.equals("")){
      JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
    }
    if(observaciones.equals("")){
        AREA.setText("Sin observaciones");
      observaciones="Sin observaciones";
    }
   
    if(!modelo.equals("") && !num_serie.equals("")){
        try{
        Connection cn=Conexion.conectar();
        String query="insert into equipos values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement pst=cn.prepareStatement(query);
        pst.setString(1,"0");
        pst.setInt(2,Idcliente_update);
      
        if(numtipo==0){
    tipo="Laptop";
    }else if(numtipo==1){
    tipo="Dektop";
    }else if(numtipo==2){
    tipo="Impresora";
    } else if(numtipo==3){
    tipo="Multifuncional";
    }
        pst.setString(3,tipo);
   
        if(nummarca==0){
        marca="Acer";
    }    else if(nummarca==1){
    marca="Alienwarw";
    }else if(nummarca==2){
    marca="Apple";
    }    else if(nummarca==3){
    marca="Asus";
    }
    else if(nummarca==4){
    marca="Brother";
    }else if(nummarca==5){
    marca="Dell";
    }else if(nummarca==6){
    marca="HP";
    }
    else if(nummarca==7){
    marca="Lenovo";
    }   
        
        pst.setString(4,marca);
        pst.setString(5,modelo);
        pst.setString(6,num_serie);
        pst.setString(7,Dia());
        pst.setString(8,Mes());
        pst.setString(9,Annio());
        pst.setString(10,observaciones);
        pst.setString(11,estatus);
        pst.setString(12,user);
        pst.setString(13,"");
        pst.setString(14,"");
        
        pst.executeUpdate();
        
      TEXTO1.setBackground(new Color(0,255,0));
      TEXTO2.setBackground(new Color(0,255,0));
      TEXTO3.setBackground(new Color(0,255,0));
      
      JOptionPane.showMessageDialog(null,"El registro fue exitoso");
      cn.close();
      this.dispose();
        }catch(SQLException E){
        System.err.println(E);
        }
    }
}
}
    public static void main(String args[]){
        RegistrarEquipo Re=new RegistrarEquipo();
        Re.setBounds(0,0,590,650);
        Re.setLocationRelativeTo(null);
        Re.setVisible(true);
        Re.setResizable(false);
    }
}