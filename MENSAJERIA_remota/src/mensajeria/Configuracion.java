package mensajeria;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import clases.Conexiones;
import java.awt.event.*;
public class Configuracion extends JFrame implements ActionListener{
    private JButton BOTON1,BOTON2,BOTON3,BOTON4;
    private JLabel label1,label2,label3,label4,label5;
    public Configuracion(){
    setLayout(null);
  setDefaultCloseOperation(EXIT_ON_CLOSE);
    setTitle("Configuracion");
    
         setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    
    label1=new JLabel("Configuracion");
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    BOTON1=new JButton();
    BOTON1.setBounds(20,80,200,120);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    ImageIcon ac=new ImageIcon("src/images/Modificar.png");
    Icon actualizar=new ImageIcon(ac.getImage().getScaledInstance(BOTON1.getWidth(),BOTON1.getHeight(),Image.SCALE_DEFAULT));
    BOTON1.setIcon(actualizar);
    repaint();
    
    
    label2=new JLabel("Actualizar datos");
    label2.setBounds(50,220,300,30);
    add(label2);
     /*
    BOTON2=new JButton();
    BOTON2.setBounds(280,80,200,120);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
     ImageIcon os=new ImageIcon("src/images/noc.png");
     Icon nocturno=new ImageIcon(os.getImage().getScaledInstance(BOTON2.getWidth(), BOTON2.getHeight(), Image.SCALE_DEFAULT));
    BOTON2.setIcon(nocturno);
    repaint(); 
    
    label3=new JLabel("Modo oscuro");
    label3.setBounds(340,220,300,30);
    add(label3);
    
  
    BOTON3=new JButton();
    BOTON3.setEnabled(false);
    BOTON3.setBounds(540,80,200,120);
    BOTON3.addActionListener(this);
    add(BOTON3);
    
   ImageIcon desos=new ImageIcon("src/images/modobrillante.png");
    Icon modobrillante=new ImageIcon(desos.getImage().getScaledInstance(BOTON3.getWidth(), BOTON3.getHeight(), Image.SCALE_DEFAULT));
    BOTON3.setIcon(modobrillante);
    repaint();
    
    label4=new JLabel("Desactivar modo oscuro");
    label4.setBounds(570,220,300,30);
    add(label4);
    */
    BOTON4=new JButton("Regresar");
    BOTON4.setBounds(10,420,200,30);
    BOTON4.addActionListener(this);
    add(BOTON4);
    
    label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label5.setBounds(100,470,300,30);
    add(label5);
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
          ActualizarDatos C=new ActualizarDatos();
    C.setBounds(0,0,500,600);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    this.setVisible(false);
        }
        if(A.getSource()==BOTON2){
            BOTON2.setEnabled(false);
        BOTON3.setEnabled(true);
        try{
        Connection cn=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
        String qu="update PANTALLA set modo=? ";
        PreparedStatement pst=cn.prepareStatement("");
        cn.close();
        }catch(Exception E){}
        }
        if(A.getSource()==BOTON3){
            BOTON2.setEnabled(true);
            BOTON3.setEnabled(false);
        try{
        Connection cn1=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
        cn1.close();
        }catch(Exception E){}
        }
    if(A.getSource()==BOTON4){
 Opciones O=new Opciones();
 O.setBounds(0,0,800,320);
 O.setVisible(true);
 O.setResizable(false);
 O.setLocationRelativeTo(null);
 this.setVisible(false);
    }
    }
    public static void main(String args[]){
    Configuracion C=new Configuracion();
    C.setBounds(0,0,400,510);
    C.setVisible(true);
    C.setLocationRelativeTo(null);
    }
}
