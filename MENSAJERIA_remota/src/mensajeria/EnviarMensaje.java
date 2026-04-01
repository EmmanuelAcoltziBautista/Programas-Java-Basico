package mensajeria;
import javax.swing.*;
import clases.Conexiones;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;
public class EnviarMensaje extends JFrame implements ActionListener{
    private JLabel label1,label2,label3;
    private JButton BOTON1,BOTON2;
    private JScrollPane DESPLAZAR;
    private JTextArea AREA1;
    int id_usuario;
    int emisor;
    String MensajeDelEmisor="";
    private JTextField TEXTO1,TEXTO2;
    public EnviarMensaje(){
        setLayout(null);
        
        //setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        Secion S=new Secion();
        id_usuario=S.id;
                
        label1=new JLabel("Enviar mensaje");
        label1.setFont(new Font("Andale Mono",1,20));
        label1.setBounds(100,0,300,60);
        add(label1);
        
        label2=new JLabel("Para:");
        label2.setBounds(10,80,200,30);
        add(label2);
        
        TEXTO1=new JTextField();
        TEXTO1.setBounds(10,130,200,30);
        add(TEXTO1);
        
        label3=new JLabel("Escribe el mensaje");
        label3.setBounds(10,180,200,30);
        add(label3);
        
        AREA1=new JTextArea();
        DESPLAZAR=new JScrollPane(AREA1);
        DESPLAZAR.setBounds(10,230,200,200);
        add(DESPLAZAR);
        
        BOTON1=new JButton("Enviar");
        BOTON1.setBounds(250,230,200,30);
        BOTON1.addActionListener(this);
        add(BOTON1);
        
        BOTON2=new JButton("Regresar");
        BOTON2.setBounds(250,280,200,30);
        BOTON2.addActionListener(this);
        add(BOTON2);
        
             setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
      setDefaultCloseOperation(EXIT_ON_CLOSE);
        
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
        String PARA=TEXTO1.getText().trim();
        String MENSAJE=AREA1.getText();
        if(PARA.equals("") || MENSAJE.equals("")){
            JOptionPane.showMessageDialog(null,"debes de llenar todos los campos");
        }
        
        if(!PARA.equals("") && !MENSAJE.equals("")){
        int ID_PARA=Integer.parseInt(PARA);
        
        
        
        
        
          try{
    Connection c=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
    String q="select MENSAJE from MENSAJE where id_receptor='"+ID_PARA+"'";
    PreparedStatement pst=c.prepareStatement(q);
    ResultSet r=pst.executeQuery();
    if(r.next()){
//        emisor=r.getInt("id_transmisor");
        MensajeDelEmisor=r.getString("MENSAJE");
    }
    }catch(Exception E){}
        
        
        
        
        
    /*
        try{     
            
            Connection c=DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
            PreparedStatement pst1=c.prepareStatement("select id_transmisor where id_receptor="+id_usuario+"'");
            ResultSet rs=pst1.executeQuery();
            if(rs.next()){
            int trans=rs.getInt("id_transmisor");
            if(trans==1){
            }
            }
        }catch(Exception E){} 
                 */try{
          Connection cn2=Conexiones.conectar();//DriverManager.getConnection("jdbc:mysql://localhost/ME","root","");
          PreparedStatement pst=cn2.prepareStatement("insert into MENSAJE values (?,?,?,?)");
          pst.setString(1,"0");
          pst.setInt(2,ID_PARA);
          pst.setInt(3,id_usuario);
          pst.setString(4,MENSAJE+"      ");
          pst.executeUpdate();
        JOptionPane.showMessageDialog(null,"El mensaje se envio");
                 }catch(SQLException E){
          System.err.println(E);
          }
                
        }
        
    }
    if(A.getSource()==BOTON2){
 Opciones O=new Opciones();
 O.setBounds(0,0,800,320);
 O.setVisible(true);
 O.setResizable(false);
 O.setLocationRelativeTo(null);
 this.setVisible(false);
    }
    }
    public static void main(String args[]){
    EnviarMensaje E=new EnviarMensaje();
    E.setBounds(0,0,500,500);
    E.setVisible(true);
    E.setLocationRelativeTo(null);
    }
}
