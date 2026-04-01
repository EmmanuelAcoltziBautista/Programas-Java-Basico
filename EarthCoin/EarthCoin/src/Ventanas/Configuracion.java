package Ventanas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Configuracion extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label8,label9,label10,label11,label12;
    private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4,TEXTO5;
    private JButton BOTON1,BOTON2;
    int cuenta;
    private JPasswordField CONTRASENA1,CONTRASENA2;
    
     String conexion;
    String usuarioconexion;
    String contrasenaconexion;
    private JTextField COMBO2;
    
    public Configuracion(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    setTitle("Editar datos");
    
    label1=new JLabel("Editar datos");
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    label2=new JLabel("Nombre");
    label2.setFont(new Font("Andale Mono",1,15));
    label2.setBounds(10,80,200,30);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setFont(new Font("Andale Mono",1,15));
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setBounds(10,130,200,30);
    add(TEXTO1);
    
    label9=new JLabel("Apellido Paterno");
    label9.setFont(new Font("Andale Mono",1,15));
    label9.setBounds(210,80,200,30);
    add(label9);
    
      TEXTO4=new JTextField();
    TEXTO4.setFont(new Font("Andale Mono",1,15));
    TEXTO4.setHorizontalAlignment(JTextField.CENTER);
    TEXTO4.setBounds(210,130,200,30);
    add(TEXTO4);
    
    label10=new JLabel("Apellido Materno");
    label10.setFont(new Font("Andale Mono",1,15));
    label10.setBounds(410,80,200,30);
    add(label10);
    
    TEXTO5=new JTextField();
    TEXTO5.setFont(new Font("Andale Mono",1,15));
    TEXTO5.setHorizontalAlignment(JTextField.CENTER);
    TEXTO5.setBounds(410,130,200,30);
    add(TEXTO5);
    
    label3=new JLabel("Telefono");
    label3.setFont(new Font("Andale Mono",1,15));
    label3.setBounds(10,180,300,30);
    add(label3);
    
    TEXTO2=new JTextField();
    TEXTO2.setFont(new Font("Andale Mono",1,15));
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBounds(10,230,200,30);
    add(TEXTO2);
    
    label4=new JLabel("Correo electronico");
    label4.setFont(new Font("Andale Mono",1,15));
    label4.setBounds(10,280,300,30);
    add(label4);
    
    TEXTO3=new JTextField();
    TEXTO3.setFont(new Font("Andale Mono",1,15));
    TEXTO3.setHorizontalAlignment(JTextField.CENTER);
    TEXTO3.setBounds(10,330,200,30);
    add(TEXTO3);

    
    label12=new JLabel("Fecha de nacimiento");
    label12.setFont(new Font("Andale Mono",1,15));
    label12.setForeground(new Color(255,255,255));
    label12.setBounds(280,280,300,30);
    add(label12);
    
       COMBO2 = new JTextField();
    COMBO2.setFont(new Font("Andale Mono",1,15));
    COMBO2.setForeground(new Color(255,255,255));
    COMBO2.setBackground(new Color(155,155,255));
    /*for(int i=1;i<=31;i++){
    COMBO2.addItem(i);
    }*/
COMBO2.setHorizontalAlignment(JTextField.CENTER);
    COMBO2.setBounds(280,330,200,30);
    add(COMBO2);
    

    
    label5=new JLabel("Cambiar contraseña");
    label5.setFont(new Font("Andale Mono",1,15));
    label5.setBounds(10,380,200,30);
    add(label5);
    
    CONTRASENA1=new JPasswordField();
    CONTRASENA1.setHorizontalAlignment(JPasswordField.CENTER);
    CONTRASENA1.setFont(new Font("Andale Mono",1,15));
    CONTRASENA1.setBounds(10,430,200,30);
    add(CONTRASENA1);
    
    BOTON1=new JButton("Modificar");
    BOTON1.setFont(new Font("Andale Mono",1,15));
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBounds(10,580,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton("Regresar");
  BOTON2.setFont(new Font("Andale Mono",1,15));
    BOTON2.setBackground(new Color(155,155,255));
    BOTON2.setForeground(new Color(255,255,255));
    BOTON2.setBounds(235,580,200,30);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    label8=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label8.setBounds(100,630,300,30);
    add(label8);

    
    label1.setForeground(new Color(255,255,255));
    label2.setForeground(new Color(255,255,255));
    label3.setForeground(new Color(255,255,255));
    label4.setForeground(new Color(255,255,255));
    label5.setForeground(new Color(255,255,255));
    //label6.setForeground(new Color(255,255,255));
    label8.setForeground(new Color(255,255,255));
    label9.setForeground(new Color(255,255,255));
    label10.setForeground(new Color(255,255,255));

    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO3.setBackground(new Color(155,155,255));
    TEXTO4.setBackground(new Color(155,155,255));
    TEXTO5.setBackground(new Color(155,155,255));
    CONTRASENA1.setBackground(new Color(155,155,255));
    //CONTRASENA2.setBackground(new Color(155,155,255));
  
 
       TEXTO1.setForeground(new Color(255,255,255));
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO3.setForeground(new Color(255,255,255));
    TEXTO4.setForeground(new Color(255,255,255));
    TEXTO5.setForeground(new Color(255,255,255));
    CONTRASENA1.setForeground(new Color(255,255,255));
    //CO/NTRASENA2.setForeground(new Color(255,255,255));
 
    //pido el numero de cuenta 
    
    IniciarSecion Iniciar=new IniciarSecion();
    cuenta=Iniciar.numero;
    
    //pido los valores de la conexion
    Conexion con=new Conexion();
     conexion=con.conexion;
     usuarioconexion=con.usuario;
     contrasenaconexion=con.contrasena;
    
    //insercion de datos
    
    try{
    Connection cn=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
    PreparedStatement pst=cn.prepareStatement("select * from cuentas where id="+cuenta+"");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        TEXTO1.setText(rs.getString("Nombre"));
        TEXTO4.setText(rs.getString("ApellidoPaterno"));
        TEXTO5.setText(rs.getString("ApellidoMaterno"));
        TEXTO2.setText(rs.getString("Numero"));
        TEXTO3.setText(rs.getString("correo"));
        CONTRASENA1.setText(rs.getString("contrasena"));
        COMBO2.setText(rs.getString("FechaNacimiento"));
    }
    }catch(Exception E){}
    
    
    
    label11=new JLabel();
    label11.setBounds(0,0,700,700);
    add(label11);

    ImageIcon im=new ImageIcon("src/ventanas/2.PNG");
    Icon i=new ImageIcon(im.getImage().getScaledInstance(label11.getWidth(),label11.getHeight(), Image.SCALE_DEFAULT));
    label11.setIcon(i);
    
    
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
        String nombre=TEXTO1.getText().trim();
        String apellidoPaterno=TEXTO4.getText().trim();
        String apellidoMaterno=TEXTO5.getText().trim();
        String numero=TEXTO2.getText().trim();
        String correo=TEXTO3.getText();
        String contrasena1=CONTRASENA1.getText();
       String Fecha=COMBO2.getText().trim();
        if(nombre.equals("") || apellidoPaterno.equals("")||apellidoMaterno.equals("") ||numero.equals("") || correo.equals("") || contrasena1.equals("") || Fecha.equals("")){
            JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
        }
        if(nombre.equals("")){
        TEXTO1.setBackground(new Color(255,0,0));
        }
      if(Fecha.equals("")){
        COMBO2.setBackground(new Color(255,0,0));
        }  
        if(apellidoPaterno.equals("")){
        TEXTO4.setBackground(new Color(255,0,0));
        }
            if(apellidoMaterno.equals("")){
        TEXTO5.setBackground(new Color(255,0,0));
        }
        if(numero.equals("")){
            TEXTO2.setBackground(new Color(255,0,0));
        }
        if(correo.equals("")){
            TEXTO3.setBackground(new Color(255,0,0));
        }
        if(contrasena1.equals("")){
            CONTRASENA1.setBackground(new Color(255,0,0));
        }
        if(!nombre.equals("") && !apellidoPaterno.equals("") && !apellidoMaterno.equals("") && !numero.equals("") && !correo.equals("") && !contrasena1.equals("") && !Fecha.equals("")){
            
         try{
         Connection cn1=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
         String query="update CUENTAS set Nombre = ?, ApellidoPaterno = ?, ApellidoMaterno = ?, Numero = ?, Correo = ?, FechaNacimiento = ?, Contrasena = ?  where id='"+cuenta+"'";
         PreparedStatement pst1=cn1.prepareStatement(query);
         pst1.setString(1,nombre);
         pst1.setString(2,apellidoPaterno);
         pst1.setString(3,apellidoMaterno);
         pst1.setString(6,Fecha);
         pst1.setString(4,numero);
         pst1.setString(5,correo);
         pst1.setString(7,contrasena1);
         pst1.executeUpdate();
         correcto();
         }catch(Exception E){}
        }
    }
    if(A.getSource()==BOTON2){
        Menu M=new Menu();
        M.setBounds(0,0,500,500);
        M.setLocationRelativeTo(null);
        M.setVisible(true);
        M.setResizable(false);
        this.setVisible(false);
    }
    }
    public void correcto(){
        TEXTO1.setBackground(new Color(0,255,0));
        TEXTO2.setBackground(new Color(0,255,0));
        TEXTO3.setBackground(new Color(0,255,0));
        TEXTO4.setBackground(new Color(0,255,0));
        TEXTO5.setBackground(new Color(0,255,0));
        COMBO2.setBackground(new Color(0,255,0));
        CONTRASENA1.setBackground(new Color(0,255,0));
      
        JOptionPane.showMessageDialog(null,"Tu cuenta se edito con exito");
    }
    public static void main(String args[]){
    Configuracion C=new Configuracion();
    C.setBounds(0,0,700,700);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    C.setResizable(false);
    }
}
