package ventanas;
import clases.Conexion;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Capturista extends JFrame implements ActionListener{
    String user="",user_admin="";
    int secion;
    private JLabel label1,label2,label3,label4,label5,label6;
    private JButton BOTON1,BOTON2,BOTON3;
    public Capturista(){
    setLayout(null);
   Login v=new Login();
    user=v.user;
    
    Administrador AD=new Administrador();
    secion=AD.secion_usuario;
    
    
    if(secion==1){
           setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }else{
           setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
    
    setTitle("Capturista - Secion de "+user);    
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    
    label1=new JLabel();
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setForeground(new Color(255,255,255));
    label1.setBounds(10,10,500,60);
    add(label1);
    
    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select nombre_usuario from usuarios where username='"+user+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        user_admin=rs.getString("nombre_usuario");
label1.setText("Bienvenido "+user_admin);
    }
    }catch(SQLException E){}
    
    ImageIcon imagen1=new ImageIcon("src/images/add.png");
    
    BOTON1=new JButton(imagen1);
    BOTON1.setBounds(50,80,120,120);
    BOTON1.setBorderPainted(false);
    BOTON1.addActionListener(this);
    BOTON1.setBackground(new Color(240,240,240));
    add(BOTON1);
    
    label2=new JLabel("Registrar Cliente");
    label2.setBounds(50,200,200,30);
    label2.setForeground(new Color(255,255,255));
    add(label2);
    
    ImageIcon imagen2=new ImageIcon("src/images/informationuser.png");
    
    BOTON2=new JButton(imagen2);
    BOTON2.setBounds(210,80,120,120);
    BOTON2.setBorderPainted(false);
    BOTON2.addActionListener(this);
    BOTON2.setBackground(new Color(240,240,240));
    add(BOTON2);
    
    label3=new JLabel("Gestionar Clientes");
label3.setForeground(new Color(255,255,255));
    label3.setBounds(210,200,200,30);
    add(label3);
    
    ImageIcon imagen3=new ImageIcon("src/images/impresora.png");
    
    BOTON3=new JButton(imagen3);
    BOTON3.setBackground(new Color(240,240,240));
    BOTON3.setBorderPainted(false);
    BOTON3.setBounds(380,80,120,120);
    BOTON3.addActionListener(this);
    add(BOTON3);
    
    label4=new JLabel("Imprimir Clientes");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(380,200,200,30);
    add(label4);
    
    label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label5.setBounds(150,250,300,30);
    add(label5);
        
    label6=new JLabel();
    label6.setBounds(0,0,600,330);
    add(label6);
    
    ImageIcon i=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(i.getImage().getScaledInstance(label6.getWidth(),label6.getHeight(),Image.SCALE_DEFAULT));
    label6.setIcon(fondo);
    repaint();
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
    RegistroClientes R=new RegistroClientes();
   R.setResizable(false);
     R.setBounds(0,0,500,550);
     R.setVisible(true);
 R.setLocationRelativeTo(null);    
    }
    if(A.getSource()==BOTON2){
            GestionClientes Ge=new GestionClientes();
    Ge.setBounds(0,0,600,350);
    Ge.setVisible(true);
    Ge.setLocationRelativeTo(null);
    Ge.setResizable(false);
    }
    if(A.getSource()==BOTON3){
    ListaClientes l=new ListaClientes();
    l.Lista();
    }
    }
    public static void main(String args[]){
        Capturista C=new Capturista();
        C.setBounds(0,0,600,330);
        C.setVisible(true);
        C.setResizable(false);
    C.setLocationRelativeTo(null);
    }
}