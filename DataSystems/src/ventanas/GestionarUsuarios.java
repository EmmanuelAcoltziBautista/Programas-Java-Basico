package ventanas;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.JTable;
import java.sql.*;
import clases.Conexion;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.awt.*;
public class GestionarUsuarios extends JFrame implements ActionListener{
    private JLabel label1,label2,label3;
    private JTable tabla;
    String user="";
    private JScrollPane DESPLAZAR;
    public static String user_update="";
    public GestionarUsuarios(){
        setLayout(null);
       DefaultTableModel model=new DefaultTableModel();
        setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
        
        Login l=new Login();
        user=l.user;
        
        setTitle("Ususarios registrados - Secion de "+user);
        
        label1=new JLabel("Usuarios registrados");
        label1.setFont(new Font("Andale Mono",1,20));
        label1.setForeground(new Color(255,255,255));
        label1.setBounds(200,0,300,30);
        add(label1);

        tabla=new JTable();
        DESPLAZAR=new JScrollPane(tabla);
        DESPLAZAR.setBounds(10,80,630,180);
        add(DESPLAZAR);

        try{
        Connection cn=Conexion.conectar();
        PreparedStatement pst=cn.prepareStatement("select id_usuario,nombre_usuario,username,tipo_nivel,estatus from usuarios ");
        ResultSet rs=pst.executeQuery();
      
         tabla=new JTable(model);
        DESPLAZAR.setViewportView(tabla);
        model.addColumn("");
        model.addColumn("Nombre");
        model.addColumn("Username");
        model.addColumn("Permisos");
        model.addColumn("Estatus");
        
        while(rs.next()){
        Object[] fila =new Object[5];
        for(int i=0;i<5;i++){
            fila[i]=rs.getObject(i+1);
        }
        model.addRow(fila);
        }
        cn.close();
        }catch(SQLException E){
        System.err.print("error al llenar la tabla");
        }
        
        tabla.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent E){
            int fila_point=tabla.rowAtPoint(E.getPoint());
            int columna_point=2;
            if(fila_point> -1){
                user_update=(String)model.getValueAt(fila_point,columna_point);
                InformacionUsuario I=new InformacionUsuario();
                I.setBounds(0,0,600,600);
                I.setResizable(false);
                I.setLocationRelativeTo(null);
                I.setVisible(true);

                }
        }
        });
        
        label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
        label2.setBounds(200,290,300,60);
        add(label2);
        
      label3=new JLabel();
      label3.setBounds(0,0,650,380);
      add(label3);
        
      ImageIcon i=new ImageIcon("src/images/wallpaperPrincipal.jpg");
      Icon icono=new ImageIcon(i.getImage().getScaledInstance(label3.getWidth(), label3.getHeight(), Image.SCALE_DEFAULT));
      label3.setIcon(icono);
      this.repaint();
      
    }
    @Override
    public void actionPerformed(ActionEvent A){
    }
    public static void main(String args[]){
    GestionarUsuarios G=new GestionarUsuarios();
    G.setBounds(0,0,650,380);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);
    }
}
