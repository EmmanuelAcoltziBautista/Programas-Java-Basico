package mensajeria;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;
import clases.Conexiones;
public class Secion extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5;
    private JTextField TEXTO1;
    public static int id;
    private JPasswordField CONTRASENA;
    private JButton BOTON1,BOTON2;
    public Secion(){
        setLayout(null);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        label1=new JLabel();
        label1.setBounds(100,0,300,200);
        add(label1);
        
        ImageIcon im=new ImageIcon("src/images/ico.png");
        Icon ico=new ImageIcon(im.getImage().getScaledInstance(label1.getWidth(), label1.getHeight(),Image.SCALE_DEFAULT));
        label1.setIcon(ico);
        repaint();
        
                label2=new JLabel("Ingresa tu usuario");
                label2.setBounds(150,200,200,30);
                add(label2);
        
                TEXTO1=new JTextField();
                TEXTO1.setFont(new Font("Andale Mono",1,20));
                TEXTO1.setHorizontalAlignment(JTextField.CENTER);
                TEXTO1.setBounds(100,250,200,30);
                add(TEXTO1);
                
                label3=new JLabel("Ingresa tu contrasena");
                label3.setBounds(150,300,200,30);
                add(label3);
                
                CONTRASENA=new JPasswordField();
                CONTRASENA.setFont(new Font("Andale Mono",1,20));
                CONTRASENA.setHorizontalAlignment(JTextField.CENTER);
                CONTRASENA.setBounds(100,350,200,30);
                add(CONTRASENA);
                
                BOTON1=new JButton("Acceder");
                BOTON1.setFont(new Font("Andale Mono",1,20));
                BOTON1.setBounds(100,400,200,30);
                BOTON1.addActionListener(this);
                add(BOTON1);
                
                BOTON2=new JButton("Crear una cuenta");
                BOTON2.setFont(new Font("Andale Mono",1,20));
                BOTON2.setBounds(100,450,200,30);
                BOTON2.addActionListener(this);
                add(BOTON2);
                
                label4=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
                label4.setBounds(100,500,300,30);
                add(label4);
                
                
                  setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
    String usuario=TEXTO1.getText();
    String contrasena=CONTRASENA.getText();
    if(usuario.equals("") || contrasena.equals("")){
    JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
    }        
    
            if(!usuario.equals("") && !contrasena.equals("")){
                try{
                    id=Integer.parseInt(usuario);
        Connection cn=Conexiones.conectar();
        String query="select id,CONTRASENA from USUARIOS where id='"+id+"' and CONTRASENA='"+contrasena+"'";
        PreparedStatement pst=cn.prepareStatement(query);
        ResultSet rs=pst.executeQuery();
        if(rs.next()){
    Opciones O=new Opciones();
 O.setBounds(0,0,800,320);
 O.setVisible(true);
 O.setResizable(false);
 O.setLocationRelativeTo(null);

    this.setVisible(false);
        }else{
        JOptionPane.showMessageDialog(null,"los campos son incorrectos");
        }
        }catch(Exception E){}
        }
    }
        if(A.getSource()==BOTON2){
            CrearCuenta C=new CrearCuenta();
    C.setBounds(0,0,500,600);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
        }
    }
    public static void main(String args[]){
    Secion S=new Secion();
    S.setBounds(0,0,500,600);
    S.setLocationRelativeTo(null);
    S.setVisible(true);
    }
}
