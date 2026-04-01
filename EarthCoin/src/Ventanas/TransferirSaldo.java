package Ventanas;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class TransferirSaldo extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6;
    private JButton BOTON1,BOTON2;
    int Secion;
    int s;
     int TuSaldo;
    int SaldoTotal;
    private JTextField TEXTO1,TEXTO2;
    public TransferirSaldo(){
    setLayout(null);
    setTitle("Tranferir saldo");
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setIconImage(new ImageIcon(getClass().getResource("ico.png")).getImage());
    
    label1=new JLabel("Enviar EarthCoins");
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    label2=new JLabel("Ingresa el numero de cuenta a quien enviar");
    label2.setForeground(new Color(255,255,255));
    label2.setFont(new Font("Andale Mono",1,15));
    label2.setBounds(20,80,350,30);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO1.setForeground(new Color(255,255,255));
    TEXTO1.setFont(new Font("Andale Mono",1,15));
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setBounds(20,130,200,30);
    add(TEXTO1);
    
    label3=new JLabel("Ingresa el monto a enviar");
    label3.setFont(new Font("Andale Mono",1,15));
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(20,180,200,30);
    add(label3);
    
    TEXTO2=new JTextField();
    TEXTO2.setFont(new Font("Andale Mono",1,15));
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBounds(20,230,200,30);
    add(TEXTO2);
    
    BOTON1=new JButton("Enviar");
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBounds(250,130,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton("Regresar");
    BOTON2.setForeground(new Color(255,255,255));
    BOTON2.setBackground(new Color(155,155,255));
    BOTON2.setBounds(20,370,200,30);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    label5=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label5.setForeground(new Color(255,255,255));
    label5.setBounds(100,400,300,30);
    add(label5);
    
    label6=new JLabel();
    label6.setBounds(0,0,500,500);
    add(label6);


//fondo    


ImageIcon im=new ImageIcon("src/ventanas/2.png");
    Icon i=new ImageIcon(im.getImage().getScaledInstance(label6.getWidth(), label6.getHeight(), Image.SCALE_DEFAULT));
   label6.setIcon(i);


//recupera el numero de cuenta 
    
    IniciarSecion I=new IniciarSecion();
    Secion=I.numero;
           
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
//datos para conectarse a la base de datos
        
            Conexion con=new Conexion();
            String conexion=con.conexion;
            String contrasenaconexion=con.contrasena;
            String usuarioconexion=con.usuario;
            
            
            
            String NUM=TEXTO1.getText();

            String Cantidad=TEXTO2.getText();
           
            //Verifica que los campos no esten vacios
            
            if(NUM.equals("")){
                TEXTO1.setBackground(new Color(255,0,0));
            }
            if(Cantidad.equals("")){
                TEXTO2.setBackground(new Color(255,0,0));
            }
            if(NUM.equals("") || Cantidad.equals("")){
            JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
            }
            
            //si tiene algo entra a la siguiente condicion
            
            if(!NUM.equals("") && !Cantidad.equals("")){
                //parse de string a entrero
            int Cuenta=Integer.parseInt(NUM);
            double Saldo=Double.parseDouble(Cantidad);
            try{
            Connection cn1=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
            
            //Pregunto cuanto saldo tiene al que le voy a enviar
            
            PreparedStatement pst=cn1.prepareStatement("select SALDO from SALDOTOTAL where PARA='"+Cuenta+"'");
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
                SaldoTotal=rs.getInt("SALDO");
            }
            }catch(Exception E){}
            


            //Cuanto saldo tiene el que enviara
                    try{
                
            Connection cn1=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
            PreparedStatement pst=cn1.prepareStatement("select SALDO from SALDOTOTAL where PARA='"+Secion+"'");
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
                TuSaldo=rs.getInt("SALDO");
            }
            }catch(Exception E){}
            
            //Verifica que el que envia tenga saldo para que no se generen numeros negativos
            
            if(Saldo>TuSaldo){
           JOptionPane.showMessageDialog(null,"No tienes suficientes EarthCoins");
           }
            
            
            //SI tiene saldo continua con la transaccion
            
            
            else{
            try{
                

//esto solo para llenar la tabla de quien recibiste y todo eso
                
                
            Connection cn=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
            PreparedStatement pst=cn.prepareStatement("insert into SALDOENVIADO values(?,?,?,?)");
            pst.setString(1,"0");
            pst.setInt(2,Secion);
            pst.setInt(3,Cuenta);
            pst.setDouble(4, Saldo);
            pst.executeUpdate();
           cn.close();
            }catch(Exception E){}
            try{
                
                //aqui al que recibe se le suma lo que tiene mas lo que envia
                
            Connection cn3=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
            PreparedStatement pst=cn3.prepareStatement("update SALDOTOTAL set SALDO=? where PARA='"+Cuenta+"'");
            pst.setDouble(1,SaldoTotal+Saldo);
            pst.executeUpdate();
            }catch(Exception E){}
            try{
                
                //aqui pregunto cuanto saldo tiene el que envia
                
            Connection cn4=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
            PreparedStatement pst=cn4.prepareStatement("select SALDO from SALDOTOTAL where PARA='"+Secion+"'");
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
            s=rs.getInt("SALDO");
            }
            }catch(Exception E){
           
            }
            
            //aqui resto lo tiene menos lo que envio
            
           try{
           Connection cn5=DriverManager.getConnection(conexion,usuarioconexion,contrasenaconexion);
           PreparedStatement pst=cn5.prepareStatement("update SALDOTOTAL set SALDO=? where PARA='"+Secion+"'");
           pst.setDouble(1,s-Saldo);
           pst.executeUpdate();
           correcto();
           }catch(Exception E){}
           } }
           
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
        JOptionPane.showMessageDialog(null,"La transferencia se realizo con exito");
  
    }
    public static void main(String args[]){
        TransferirSaldo T=new TransferirSaldo();
        T.setBounds(0,0,500,500);
        T.setVisible(true);
        T.setLocationRelativeTo(null);
        T.setResizable(false);
    }
}
