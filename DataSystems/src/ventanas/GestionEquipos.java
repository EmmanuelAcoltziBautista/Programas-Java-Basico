package ventanas;
import clases.Conexion;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
public class GestionEquipos extends JFrame implements ActionListener{
    private JComboBox  COMBO1;
    private JLabel label1,label2,label3;
    private JButton BOTON1;
    private JScrollPane DESPLAZAR;
    private JTable TABLA;
    String user="";
    public static String id_equipo_update;
            DefaultTableModel modelo=new DefaultTableModel();
    public GestionEquipos(){
        setLayout(null);
       // DefaultTableModel model=new DefaultTableModel();
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Tecnico T=new Tecnico();
        user=T.user;
        
        setTitle("Gestion de equipos - Secion de "+user);
        
        label1=new JLabel("Equipos registrados");
        label1.setForeground(new Color(255,255,255));
        label1.setFont(new Font("Andale Mono",1,20));
        label1.setBounds(100,0,300,60);
        add(label1);
        
        
        COMBO1=new JComboBox();
        COMBO1.addItem("Todos");
        COMBO1.addItem("Nuevo ingreso");
        COMBO1.addItem("No reparado");
        COMBO1.addItem("En revision");
        COMBO1.addItem("Reparado");
        COMBO1.addItem("Entregado");
        COMBO1.setBounds(300,80,200,30);
        add(COMBO1);
        
        TABLA=new JTable();
        DESPLAZAR=new JScrollPane();
        DESPLAZAR.setBounds(10,130,550,350);
        add(DESPLAZAR);
        
        BOTON1=new JButton("Mostrar");
        BOTON1.setBackground(new Color(155,155,255));
        BOTON1.setForeground(new Color(255,255,255));
        BOTON1.setBounds(300,500,200,30);
        BOTON1.addActionListener(this);
        add(BOTON1);
        
       label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
       label2.setBounds(100,530,300,30);
       add(label2);
        
       label3=new JLabel();
       label3.setBounds(0,0,600,600);
       add(label3);
        
       ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
       Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label3.getWidth(),label3.getHeight(),Image.SCALE_DEFAULT));
       label3.setIcon(fondo);
       repaint();
  
       setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
       
       try{
       
            Connection cn=Conexion.conectar();
        String query1="select id_equipo,tipo_equipo,marca,estatus from equipos";
        PreparedStatement pst=cn.prepareStatement(query1);
        ResultSet rs=pst.executeQuery();
        
        TABLA=new JTable(modelo);
       DESPLAZAR.setViewportView(TABLA);
       modelo.addColumn("");
       modelo.addColumn("Tipo");
       modelo.addColumn("Marca");
       modelo.addColumn("Estatus");
        
        while(rs.next()){
        Object[] fila=new Object[4];
        for(int i=0; i<4; i++){
            fila[i]=rs.getString(i+1);
        }
        modelo.addRow(fila);
        }
       cn.close();
       }catch(SQLException E){}     
       
       ObtenerDatosTabla();
        
    }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){

            modelo.setRowCount(0);
            int decicion=COMBO1.getSelectedIndex();
           String estatus="";
              try{
              if(decicion==0){
                
                        try{
       
            Connection cn3=Conexion.conectar();
        String query1="select id_equipo,tipo_equipo,marca,estatus from equipos";
        PreparedStatement pst=cn3.prepareStatement(query1);
        ResultSet rs=pst.executeQuery();
    
        while(rs.next()){
        Object[] fila=new Object[4];
        for(int i=0; i<4; i++){
            fila[i]=rs.getString(i+1);
        }
        modelo.addRow(fila);
        }
       cn3.close();
       }catch(SQLException E){}
                  
                  
    }else if(decicion==1){
        estatus="Nuevo Ingreso";
    }else if(decicion==2){
           estatus="No reparado";
   }else if(decicion==3){
     estatus="En revision";
    }   else if(decicion==4){
      estatus="Reparado";
   }else if(decicion==5){
   estatus="Entregado";
      }
            
            Connection cn1=Conexion.conectar();
        String query="select id_equipo,tipo_equipo,marca,estatus from equipos where estatus='"+estatus+"'";
        PreparedStatement pst1=cn1.prepareStatement(query);
        ResultSet rs1=pst1.executeQuery();
     
        while(rs1.next()){
        Object[] fila=new Object[4];
        for(int i=0; i<4; i++){
            fila[i]=rs1.getString(i+1);
        }
        modelo.addRow(fila);
        }
        cn1.close();
        }catch(SQLException E){}
        ObtenerDatosTabla();
        }
    }
    public void ObtenerDatosTabla(){
     TABLA.addMouseListener(new MouseAdapter(){
    @Override
    public void mouseClicked(MouseEvent E){
    int fila_point=TABLA.rowAtPoint(E.getPoint());
    int columna_point=0;
    if(fila_point>-1){
    id_equipo_update=(String)modelo.getValueAt(fila_point,columna_point);
      InformacionEquipoTecnico I=new InformacionEquipoTecnico();
        I.setBounds(0,0,690,720);
        I.setVisible(true);
        I.setLocationRelativeTo(null);
        I.setResizable(false);
    }
    }
    });

    }
    public static void main(String args[]){
    GestionEquipos G=new GestionEquipos();
    G.setBounds(0,0,600,600);
    G.setVisible(true);
    G.setLocationRelativeTo(null);
    G.setResizable(false);
    }
}