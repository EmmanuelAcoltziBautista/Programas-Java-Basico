package Ventanas;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
public class IniciarSecion extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6;
    private JButton BOTON1,BOTON2;
    public static int numero;
    private JPanel PANEL;
    private JScrollPane DESPLAZAR1,DESPLAZAR2;
    private JPasswordField NUM_CUENTA,CONTRASENA;
    public IniciarSecion(){
        setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    
    
  label1=new JLabel();
        label1.setBounds(50,20,300,200);
        add(label1);
        
        ImageIcon im=new ImageIcon("SRC/ventanas/ico.png");
        Icon ico=new ImageIcon(im.getImage().getScaledInstance(label1.getWidth(), label1.getHeight(),Image.SCALE_DEFAULT));
        label1.setIcon(ico);
        repaint();

     
    label2=new JLabel("Ingresa tu numero de cuenta");
    label2.setBounds(100,350,200,30);
    add(label2);
    
    NUM_CUENTA=new JPasswordField();
    NUM_CUENTA.setFont(new Font("Andale Mono",1,20));
    NUM_CUENTA.setHorizontalAlignment(JPasswordField.CENTER);
    NUM_CUENTA.setBackground(new Color(155,155,255));
    NUM_CUENTA.setForeground(new Color(255,255,255));
    //DESPLAZAR1=new JScrollPane(NUM_CUENTA);
    NUM_CUENTA.setBounds(100,400,200,30);
    add(NUM_CUENTA);
    
    label3=new JLabel("Ingresa tu contraseña");
    label3.setBounds(100,450,200,30);
    add(label3);
    
    CONTRASENA=new JPasswordField();
    CONTRASENA.setFont(new Font("Andale Mono",1,20));
    CONTRASENA.setHorizontalAlignment(JPasswordField.CENTER);
    CONTRASENA.setForeground(new Color(255,255,255));
    CONTRASENA.setBackground(new Color(155,155,255));
//DESPLAZAR2=new JScrollPane(CONTRASENA);
    CONTRASENA.setBounds(100,500,200,30);
    add(CONTRASENA);
    
    BOTON1=new JButton("Ingresar");
//    BOTON1.setBorderPainted(false);
    BOTON1.setFont(new Font("Andale Mono",1,20));
    BOTON1.setBounds(100,550,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton("Crear cuenta");
  //  BOTON2.setBorderPainted(false);
    BOTON2.setFont(new Font("Andale Mono",1,20));
    BOTON2.setBounds(100,600,200,30);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    
    
    label6=new JLabel();
    label6.setBounds(0,0,500,700);
    add(label6);
    
  
    
    
    
    ImageIcon ima= new ImageIcon("src/ventanas/2.png");
    Icon i=new ImageIcon(ima.getImage().getScaledInstance(label6.getWidth(), label6.getHeight(), Image.SCALE_DEFAULT));
    label6.setIcon(i);
    
    label2.setForeground(new Color(255,255,255));
    label3.setForeground(new Color(255,255,255));
    BOTON1.setForeground(new Color(255,255,255));
    BOTON2.setForeground(new Color(255,255,255));
    BOTON1.setBackground(new Color(155,155,255));
    BOTON2.setBackground(new Color(155,155,255));
    
    
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
    
//Conexion con la base de datos

            Conexion con=new Conexion();
            String usuarioconexion=con.usuario;
            String conexion=con.conexion;
            String contrasenaconexion=con.contrasena;
            
            
            String n=NUM_CUENTA.getText().trim();
            String contrasena=CONTRASENA.getText();
           
            //verifica que los campos esten llenos
            
            if(n.equals("") || contrasena.equals("")){
                JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
            }
            //si estan llenos
            else{
                
                //verifica que el usuario exista
                
            try{
                numero=Integer.parseInt(n);
                Connection cn=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
                PreparedStatement pst=cn.prepareStatement("select id,Contrasena from CUENTAS where id='"+numero+"' and Contrasena='"+contrasena+"'");
                ResultSet rs=pst.executeQuery();
                //si existe
                
                if(rs.next()){
                     Menu M=new Menu();
        M.setBounds(0,0,500,500);
        M.setLocationRelativeTo(null);
        M.setVisible(true);
        M.setResizable(false);
        this.setVisible(false);
                }else {
                    //si no existe
                JOptionPane.showMessageDialog(null,"Los datos de acceso son incorrectos");
                }
           
            }catch(SQLException E1){
            System.err.print(E1);
            }
               
            }
        }
        
        //para crear cuentas nuevas
        if(A.getSource()==BOTON2){
         CrearCuenta C=new CrearCuenta();
    C.setBounds(0,0,700,700);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    C.setResizable(false);
    this.setVisible(false);
    }
    }
    @Override
  public void paint(Graphics G){
    super.paint(G);
      
      G.setColor(new Color(0,0,255));
   for(int i=1;i<=1000;i+=10){
   try{
              G.drawLine(-200,350, 800, 350-i);
             
                      
              Thread.sleep(10);
   }catch(Exception E){}
   }
    }
    public static void main(String args[]){
        IniciarSecion I=new IniciarSecion();
        I.setBounds(0,0,500,700);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
    }
}
