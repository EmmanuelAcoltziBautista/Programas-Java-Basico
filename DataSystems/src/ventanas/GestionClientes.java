package ventanas;
import clases.Conexion;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.event.MouseEvent;
public class GestionClientes extends JFrame implements ActionListener{
  private JLabel label1,label2,label3;
  private JTable tabla;
  private JScrollPane DESPLAZAR;
  String user="";
  int id;
  public static int idcliente_update;
    public GestionClientes(){
    setLayout(null);
       setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

    Login l=new Login();
    user=l.user;
    setTitle("Capturista - Secion de "+user);

    DefaultTableModel model=new DefaultTableModel();
    
    label1=new JLabel("Clientes registrados");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setForeground(new Color(255,255,255));
    label1.setBounds(100,0,300,30);
    add(label1);
    
    tabla=new JTable();
    DESPLAZAR=new JScrollPane();
    DESPLAZAR.setBounds(10,80,580,130);
    add(DESPLAZAR);
    
    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select id_cliente,nombre_cliente,mail_cliente,tel_cliente,ultima_modificacion from clientes");
    ResultSet rs=pst.executeQuery();
    tabla=new JTable(model);
    DESPLAZAR.setViewportView(tabla);
    model.addColumn("");
    model.addColumn("Nombre");
    model.addColumn("Mail");
    model.addColumn("Telefono");
    model.addColumn("Modificado por");
    
    while(rs.next()){
    Object[] fila=new Object[5];
    for(int i=0;i<5;i++){
        fila[i]=rs.getObject(i+1);
    }
    model.addRow(fila);
    }
    cn.close();
    }catch(SQLException E){
    JOptionPane.showMessageDialog(null,"Error "+E);
    }
    
    tabla.addMouseListener(new MouseAdapter(){
    @Override
    public void mouseClicked(MouseEvent E){
    int fila_point=tabla.rowAtPoint(E.getPoint());
    int columna_point=0;
    if(fila_point>-1){
    idcliente_update=(int)model.getValueAt(fila_point,columna_point);
 InformacionCliente I=new InformacionCliente();
    I.setBounds(0,0,600,700);
    I.setResizable(false);
    I.setLocationRelativeTo(null);
    I.setVisible(true);
    }
    }
    });
    
    label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label2.setBounds(150,240,300,30);
    add(label2);
    
    label3=new JLabel();
    label3.setBounds(0,0,600,350);
    add(label3);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label3.getWidth(),label3.getHeight(),Image.SCALE_DEFAULT));
    label3.setIcon(fondo);
    repaint();
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    }
public static void main(String args[]){
    GestionClientes Ge=new GestionClientes();
    Ge.setBounds(0,0,600,350);
    Ge.setVisible(true);
    Ge.setLocationRelativeTo(null);
    Ge.setResizable(false);
}    
}