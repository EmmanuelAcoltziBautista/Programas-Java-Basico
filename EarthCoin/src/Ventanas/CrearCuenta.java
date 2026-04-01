package Ventanas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class CrearCuenta extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label8,label9,label10,label11,label12,label13,label14;
    private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4,TEXTO5,TEXTO6,TEXTO7;
    private JButton BOTON1,BOTON2;
    int id;
    private JComboBox COMBO1,COMBO2,COMBO3;
    private JPasswordField CONTRASENA1,CONTRASENA2;
    public CrearCuenta(){
    setLayout(null);
    setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setTitle("Crear cuenta");
    
    label1=new JLabel("Crear cuenta");
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    label2=new JLabel("Ingresa tu nombre");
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
    
    label3=new JLabel("Ingresa tu numero de telefono");
    label3.setFont(new Font("Andale Mono",1,15));
    label3.setBounds(10,180,300,30);
    add(label3);
    
    TEXTO2=new JTextField();
    TEXTO2.setFont(new Font("Andale Mono",1,15));
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBounds(10,230,200,30);
    add(TEXTO2);
    
    label4=new JLabel("Ingresa tu correo electronico");
    label4.setFont(new Font("Andale Mono",1,15));
    label4.setBounds(10,280,300,30);
    add(label4);
    
    TEXTO3=new JTextField();
    TEXTO3.setFont(new Font("Andale Mono",1,15));
    TEXTO3.setHorizontalAlignment(JTextField.CENTER);
    TEXTO3.setBounds(10,330,200,30);
    add(TEXTO3);
    
    label11=new JLabel("Fecha de nacimiento");
    label11.setFont(new Font("Andale Mono",1,15));
    label11.setForeground(new Color(255,255,255));
    label11.setBounds(280,280,300,30);
    add(label11);
    
    COMBO2=new JComboBox();
    COMBO2.setFont(new Font("Andale Mono",1,15));
    COMBO2.setForeground(new Color(255,255,255));
    COMBO2.setBackground(new Color(155,155,255));
    for(int i=1;i<=31;i++){
    COMBO2.addItem(i);
    }
//COMBO2.setHorizontalAlignment(JTextField.CENTER);
    COMBO2.setBounds(280,330,80,30);
    add(COMBO2);
    
    COMBO1=new JComboBox();
    COMBO1.addItem("Enero");
    COMBO1.addItem("Febrero");
    COMBO1.addItem("Marzo");
    COMBO1.addItem("Abril");
    COMBO1.addItem("Mayo");
    COMBO1.addItem("Junio");
    COMBO1.addItem("Julio");
    COMBO1.addItem("Agosto");
    COMBO1.addItem("Septiembre");
    COMBO1.addItem("Octubre");
    COMBO1.addItem("Noviembre");
    COMBO1.addItem("Diciembre");
    COMBO1.setForeground(new Color(255,255,255));
    COMBO1.setBackground(new Color(155,155,255));
    COMBO1.setFont(new Font("Andale Mono",1,15));
    COMBO1.setBounds(365,330,105,30);
    add(COMBO1);
    
    COMBO3=new JComboBox();
    COMBO3.setFont(new Font("Andale Mono",1,15));
    //.setHorizontalAlignment(JTextField.CENTER);
    COMBO3.setForeground(new Color(255,255,255));
    for(int i=2023;i>=1700;i--){
    COMBO3.addItem(i);
    }
    COMBO3.setBackground(new Color(155,155,255));
    COMBO3.setBounds(470,330,80,30);
    add(COMBO3);
    
    label5=new JLabel("Crea un contraseña");
    label5.setFont(new Font("Andale Mono",1,15));
    label5.setBounds(10,430-40,200,30);
    add(label5);
    
    CONTRASENA1=new JPasswordField();
    CONTRASENA1.setHorizontalAlignment(JPasswordField.CENTER);
    CONTRASENA1.setFont(new Font("Andale Mono",1,15));
    CONTRASENA1.setBounds(10,430,200,30);
    add(CONTRASENA1);
    
    label6=new JLabel("Vuelve a escribir la contraseña");
    label6.setFont(new Font("Andale Mono",1,15));
    label6.setBounds(10,480,300,30);
    add(label6);
    
    CONTRASENA2=new JPasswordField();
    CONTRASENA2.setFont(new Font("Andale Mono",1,15));
    CONTRASENA2.setHorizontalAlignment(JPasswordField.CENTER);
    CONTRASENA2.setBounds(10,530,200,30);
    add(CONTRASENA2);
    
    BOTON1=new JButton("Crear cuenta");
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
    label6.setForeground(new Color(255,255,255));
    label8.setForeground(new Color(255,255,255));
    label9.setForeground(new Color(255,255,255));
    label10.setForeground(new Color(255,255,255));

    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO3.setBackground(new Color(155,155,255));
    TEXTO4.setBackground(new Color(155,155,255));
    TEXTO5.setBackground(new Color(155,155,255));
    CONTRASENA1.setBackground(new Color(155,155,255));
    CONTRASENA2.setBackground(new Color(155,155,255));
  
 
       TEXTO1.setForeground(new Color(255,255,255));
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO3.setForeground(new Color(255,255,255));
    TEXTO4.setForeground(new Color(255,255,255));
    TEXTO5.setForeground(new Color(255,255,255));
    CONTRASENA1.setForeground(new Color(255,255,255));
    CONTRASENA2.setForeground(new Color(255,255,255));
 
    
    
    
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
        String contrasena2=CONTRASENA2.getText();
        if(nombre.equals("") || apellidoPaterno.equals("") ||numero.equals("") || correo.equals("") || contrasena1.equals("") || contrasena2.equals("")){
            JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
        }
        if(nombre.equals("")){
        TEXTO1.setBackground(new Color(255,0,0));
        }
          if(apellidoPaterno.equals("")){
        TEXTO4.setBackground(new Color(255,0,0));
        }
           /* if(apellidoMaterno.equals("")){
        TEXTO5.setBackground(new Color(255,0,0));
        }*/
        if(numero.equals("")){
            TEXTO2.setBackground(new Color(255,0,0));
        }
        if(correo.equals("")){
            TEXTO3.setBackground(new Color(255,0,0));
        }
        if(contrasena1.equals("")){
            CONTRASENA1.setBackground(new Color(255,0,0));
        }
        if(contrasena2.equals("")){
            CONTRASENA2.setBackground(new Color(255,0,0));
        }
        if(!nombre.equals("") && !numero.equals("") && !correo.equals("") && !contrasena1.equals("") && !contrasena2.equals("")){
            if(contrasena1.equals(contrasena2)){
                int dia=COMBO2.getSelectedIndex();
                int Mes=COMBO1.getSelectedIndex();
                String Annio=COMBO3.getSelectedItem().toString();
                System.out.println(Annio);
                /*for(int i=1;i<=324;i++){
                       
                   
                   }*/
                try{
                Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/EARTHCOIN","root","");
                PreparedStatement pst=cn.prepareStatement("insert into CUENTAS values(?,?,?,?,?,?,?,?)");
                pst.setString(1,"0");
                pst.setString(2,nombre);
                    pst.setString(3,apellidoPaterno);
                        pst.setString(4,apellidoMaterno);
                pst.setString(5,numero);
                pst.setString(6,correo);
                pst.setString(7,(dia+1)+"-"+(Mes+1)+"-"+Annio);
                pst.setString(8,contrasena1);
                pst.executeUpdate();
                correcto();
                }catch(Exception E){}
                try{
                Connection cn1=DriverManager.getConnection("jdbc:mysql://localhost/EARTHCOIN","root","");
                PreparedStatement pst1=cn1.prepareStatement("select id from CUENTAS where Nombre='"+nombre+"' and apellidoPaterno='"+apellidoPaterno+"' and apellidomaterno='"+apellidoMaterno+"'");
                ResultSet rs=pst1.executeQuery();
                if(rs.next()){
                     id=rs.getInt("id");
                    JOptionPane.showMessageDialog(null,"Tu numero de cuenta es: "+id+"\n Conservalo");
                   
                }
                }catch(Exception E){}
                try{
                Connection cn2=DriverManager.getConnection("jdbc:mysql://localhost/EARTHCOIN","root","");
                PreparedStatement pst=cn2.prepareStatement("insert into SALDOTOTAL values(?,?,?)");
                pst.setString(1,"0");
                pst.setInt(2,id);
                pst.setInt(3,0);
                pst.executeUpdate();
                }catch(Exception E){}
            }else {
            CONTRASENA1.setBackground(new Color(255,0,0));
            CONTRASENA2.setBackground(new Color(255,0,0));
            JOptionPane.showMessageDialog(null,"Las contraseñas no coinciden");
            }
        }
    }
    if(A.getSource()==BOTON2){
         IniciarSecion I=new IniciarSecion();
        I.setBounds(0,0,500,700);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
        this.setVisible(false);
    }
    }
    public void correcto(){
        TEXTO1.setBackground(new Color(0,255,0));
        TEXTO2.setBackground(new Color(0,255,0));
        TEXTO3.setBackground(new Color(0,255,0));
        TEXTO4.setBackground(new Color(0,255,0));
        TEXTO5.setBackground(new Color(0,255,0));
        
        CONTRASENA1.setBackground(new Color(0,255,0));
        CONTRASENA2.setBackground(new Color(0,255,0));
        JOptionPane.showMessageDialog(null,"Tu cuenta se creo con exito");
    }
    public static void main(String args[]){
    CrearCuenta C=new CrearCuenta();
    C.setBounds(0,0,700,700);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    C.setResizable(false);
    }
}
