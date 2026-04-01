package ventanas;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import clases.Conexion;
public class InformacionCliente extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8;
    private JButton BOTON1,BOTON2,BOTON3;
    private JTextField TEXTO1,TEXTO2,TEXTO3,TEXTO4,TEXTO5;
    private JTable tabla;
    private JScrollPane DESPLAZAR;
    public static int ID;
    String cliente="";
    String user="";
    public static int id_equipo;
    public InformacionCliente(){
    setLayout(null);
    GestionClientes G=new GestionClientes();
   ID=G.idcliente_update;
   Login l=new Login();
   user=l.user;
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    
    DefaultTableModel model=new DefaultTableModel();
    
    label1=new JLabel();
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    label2=new JLabel("Nombre:");
    label2.setForeground(new Color(255,255,255));
    label2.setBounds(10,80,200,30);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setBackground(new Color(155,155,255));
    TEXTO1.setForeground(new Color(255,255,255));
    TEXTO1.setBounds(10,130,200,30);
    add(TEXTO1);
    
    label3=new JLabel("em@il:");
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(10,180,200,30);
    add(label3);
    
    TEXTO2=new JTextField();
    TEXTO2.setHorizontalAlignment(JTextField.CENTER);
    TEXTO2.setBackground(new Color(155,155,255));
    TEXTO2.setForeground(new Color(255,255,255));
    TEXTO2.setBounds(10,230,200,30);
    add(TEXTO2);
    
    label4=new JLabel("Telefono:");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(10,280,200,30);
    add(label4);
    
    TEXTO3=new JTextField();
    TEXTO3.setBackground(new Color(155,155,255));
    TEXTO3.setForeground(new Color(255,255,255));
    TEXTO3.setHorizontalAlignment(JTextField.CENTER);
    TEXTO3.setBounds(10,330,200,30);
    add(TEXTO3);
    
    label5=new JLabel("Direccion:");
    label5.setForeground(new Color(255,255,255));
    label5.setBounds(10,380,200,30);
    add(label5);
    
    TEXTO4=new JTextField();
    TEXTO4.setBackground(new Color(155,155,255));
    TEXTO4.setForeground(new Color(255,255,255));
    TEXTO4.setHorizontalAlignment(JTextField.CENTER);
    TEXTO4.setBounds(10,430,200,30);
    add(TEXTO4);
    
    label6=new JLabel("Ultima modificacion:");
    label6.setForeground(new Color(255,255,255));
    label6.setBounds(10,480,200,30);
    add(label6);
    
    TEXTO5=new JTextField();
    TEXTO5.setHorizontalAlignment(JTextField.CENTER);
    TEXTO5.setForeground(new Color(255,255,255));
    TEXTO5.setBackground(new Color(155,155,255));
    TEXTO5.setBounds(10,530,200,30);
    add(TEXTO5);
    
    label7=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label7.setBounds(100,580,300,30);
    add(label7);
    
    tabla=new JTable();
    DESPLAZAR=new JScrollPane(tabla);
    DESPLAZAR.setBounds(220,120,370,300);
    add(DESPLAZAR);
    
    BOTON1=new JButton("Registrar equipo");
    BOTON1.setForeground(new Color(255,255,255));
    BOTON1.setBorderPainted(false);
    BOTON1.setBackground(new Color(155,155,255));
    BOTON1.setBounds(250,440,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton("Actualizar Cliente");
    BOTON2.setBorderPainted(false);
    BOTON2.setForeground(new Color(255,255,255));
    BOTON2.setBackground(new Color(155,155,255));
    BOTON2.setBounds(250,490,200,30);
    BOTON2.addActionListener(this);
    add(BOTON2);
    
    ImageIcon imagen=new ImageIcon("src/images/impresora.png");
    
    BOTON3=new JButton(imagen);
    BOTON3.setBorderPainted(false);
    BOTON3.setBackground(new Color(240,240,240));
    BOTON3.setBounds(470,440,120,120);
    BOTON3.addActionListener(this);
    add(BOTON3);
    
    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select * from clientes where id_cliente='"+ID+"'");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
    TEXTO1.setText(rs.getString("nombre_cliente"));
    TEXTO2.setText(rs.getString("mail_cliente"));
    TEXTO3.setText(rs.getString("tel_cliente"));
    TEXTO4.setText(rs.getString("dir_cliente"));
    TEXTO5.setText(rs.getString("ultima_modificacion"));
    cliente=rs.getString("nombre_cliente");
    setTitle("Informacion del cliente "+cliente+" - Secion de "+user);
    label1.setText("Informacion del cliente "+rs.getString("nombre_cliente"));
    }
    cn.close();
    }catch(Exception E){}
    
    try{
    Connection cn=Conexion.conectar();
    String query="select id_equipo,tipo_equipo,marca,estatus from equipos where id_cliente='"+ID+"'";
    PreparedStatement pst=cn.prepareStatement(query);
    ResultSet rs=pst.executeQuery();
    tabla=new JTable(model);
    DESPLAZAR.setViewportView(tabla);
    model.addColumn("ID equipo");
    model.addColumn("Tipo de equipo");
    model.addColumn("Marca");
    model.addColumn("Estatus");
    
      
    
    while(rs.next()){
    Object [] fila=new Object[4];
    for(int i=0;i<4;i++){
    fila[i]=rs.getObject(i+1);
    }
    model.addRow(fila);
    }
    cn.close();
    
    }catch(Exception E){}
    
    tabla.addMouseListener(new MouseAdapter(){
    @Override
    public void mouseClicked(MouseEvent E){
    int fila_point=tabla.rowAtPoint(E.getPoint());
    int columna_point=0;
    if(fila_point>-1){
    id_equipo=(int)model.getValueAt(fila_point,columna_point);
     InformacionEquipo I=new InformacionEquipo();
        I.setBounds(0,0,690,720);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
    }
    }
    });
    
    label8=new JLabel();
    label8.setBounds(0,0,600,700);
    add(label8);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label8.getWidth(),label8.getHeight(),Image.SCALE_DEFAULT));
    label8.setIcon(fondo);
    repaint();
    
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    }
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
     RegistrarEquipo R=new RegistrarEquipo();
        R.setBounds(0,0,590,650);
        R.setLocationRelativeTo(null);
        R.setVisible(true);
        R.setResizable(false);
    }
    if(A.getSource()==BOTON2){
       String name=TEXTO1.getText().trim();
       String email=TEXTO2.getText().trim();
       String telefono=TEXTO3.getText().trim();
       String Direccion=TEXTO4.getText().trim();
       
       if(name.equals("")){
        TEXTO1.setBackground(new Color(255,0,0));
       }
       if(email.equals("")){
            TEXTO2.setBackground(new Color(255,0,0));
       
       }
       if(telefono.equals("")){
        TEXTO3.setBackground(new Color(255,0,0));
       }
        if(Direccion.equals("")){
         TEXTO4.setBackground(new Color(255,0,0));
        }
        if(name.equals("") || email.equals("") || telefono.equals("") || Direccion.equals("")){
        JOptionPane.showMessageDialog(null,"Debes de llenar todos los campos");
        }
        if(!name.equals("") && !email.equals("") && !telefono.equals("") && !Direccion.equals("")){
        try{
        Connection cn=Conexion.conectar();
        String query="update clientes set nombre_cliente=?,mail_cliente=?,tel_cliente=?,dir_cliente=?,ultima_modificacion=? where id_cliente='"+ID+"'";
        PreparedStatement pst=cn.prepareStatement(query);
        pst.setString(1,name);
        pst.setString(2,email);
        pst.setString(3,telefono);
        pst.setString(4,Direccion);
        pst.setString(5,user);
        pst.executeUpdate();
        TEXTO1.setBackground(new Color(0,255,0));
        TEXTO2.setBackground(new Color(0,255,0));
        TEXTO3.setBackground(new Color(0,255,0));
        TEXTO4.setBackground(new Color(0,255,0));
        cn.close();
        JOptionPane.showMessageDialog(null,"La modificacion se realizo con exito");
       this.dispose();
        }catch(SQLException E){
        System.err.println("Error "+E);
        }
    }
    }
    if(A.getSource()==BOTON3){
    ClientePDF C=new ClientePDF();
    C.PDF();
    }
    }
    public static void main(String args[]){
    InformacionCliente I=new InformacionCliente();
    I.setBounds(0,0,600,700);
    I.setResizable(false);
    I.setLocationRelativeTo(null);
    I.setVisible(true);
    }
}
