package ventanas;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import clases.Conexion;
public class GraficaDeEstatus extends JFrame implements ActionListener{
    private JLabel label1,label2,label3,label4;
    String user="";
    int NuevoIngreso,NoReparado,EnRevision,Reparado,Entregado;
    String [] vector_estatus_nombre=new String[5];
    int [] vector_estatus_cantidad=new int[5];
    public GraficaDeEstatus(){
    setLayout(null);
 
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    Login l=new Login();
    user=l.user;
    setTitle("Tecnico - Secion de "+user);
    
    
    label1=new JLabel("Grafica de estatus");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setForeground(new Color(255,255,255));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label2.setBounds(100,500,300,30);
    add(label2);
    
    label3=new JLabel();
    label3.setBounds(0,0,700,600);
    add(label3);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label3.getWidth(),label3.getHeight(),Image.SCALE_DEFAULT));
    label3.setIcon(fondo);
    repaint();
    
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    try{
    Connection cn=Conexion.conectar();
    String query="select estatus, count(estatus) as Cantidad from equipos group by estatus";
    PreparedStatement pst=cn.prepareStatement(query);
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
    int pocicion=0;
    do{
    vector_estatus_nombre[pocicion]=rs.getString(1);
    vector_estatus_cantidad[pocicion]=rs.getInt(2);
    
    if(vector_estatus_nombre[pocicion].equalsIgnoreCase("En revision")){
    EnRevision=vector_estatus_cantidad[pocicion];
    }
    else if(vector_estatus_nombre[pocicion].equalsIgnoreCase("Entregado")){
    Entregado=vector_estatus_cantidad[pocicion];
    }
    else if(vector_estatus_nombre[pocicion].equalsIgnoreCase("No reparado")){
    NoReparado=vector_estatus_cantidad[pocicion];
    }
    else if(vector_estatus_nombre[pocicion].equalsIgnoreCase("Nuevo ingreso")){
    NuevoIngreso=vector_estatus_cantidad[pocicion];
    }
    else if(vector_estatus_nombre[pocicion].equalsIgnoreCase("Reparado")){
    Reparado=vector_estatus_cantidad[pocicion];
    }
    
    pocicion++;
    
    }while(rs.next());
    }
    }catch(SQLException E){}
    repaint();
    }
    @Override
    public void actionPerformed(ActionEvent A){
    }
    public int EstatusMasRepetido(int NuevoIngreso,int NoReparado, int EnRevision,int Reparado, int Entregado){
   if(NuevoIngreso>NoReparado && NuevoIngreso>EnRevision && NuevoIngreso>Reparado && NuevoIngreso>Entregado){
   return NuevoIngreso;
   }
   else if(NoReparado>EnRevision && NoReparado>Reparado && NoReparado>Entregado){
   return NoReparado;
   }
   else if(EnRevision>Reparado && EnRevision>Entregado){
   return EnRevision;
   }
   else if(Reparado>Entregado){
       return Reparado;
   }
   else{
   return Entregado;
   }
    }
    @Override
    public void paint(Graphics G){
        super.paint(G);
        
        int Estatus_Mas_Repetido=EstatusMasRepetido(NuevoIngreso,NoReparado,EnRevision,Reparado,Entregado);
        
        int largo_NuevoIngreso=NuevoIngreso*400/Estatus_Mas_Repetido;
        int largo_NoReparado=NoReparado*400/Estatus_Mas_Repetido;
        int largo_EnRevision=EnRevision*400/Estatus_Mas_Repetido;
        int largo_Reparado=Reparado*400/Estatus_Mas_Repetido;
        int largo_Entregado=Entregado*400/Estatus_Mas_Repetido;
        
        //nuevo ingreso
        
        G.setColor(Color.YELLOW);
        G.drawString("Nuevo ingreso ",10,130);
        G.drawString("Cantidad: "+NuevoIngreso,10,150);
        G.fillRect(200,130,largo_NuevoIngreso,40);
        
        //no reparado
        
        G.setColor(new Color(255,0,0));
        G.drawString("No reparado",10,210);
        G.drawString("Cantidad: "+NoReparado,10,230);
        G.fillRect(200,210,largo_NoReparado,40);
        //en revision
        
        //en revision

        G.setColor(new Color(0,0,0));
        G.drawString("En revision",10,290);
        G.drawString("Cantidad: "+EnRevision,10,310);
        G.fillRect(200,290,largo_EnRevision,40);

        //reparado
        
        G.setColor(new Color(255,255,255));
        G.drawString("Reparado",10,370);
        G.drawString("Cantidad: "+Reparado,10,390);
        G.fillRect(200,370,largo_Reparado,40);
        
        //entregado
        
        G.setColor(new Color(0,150,0));
        G.drawString("Entregado",10,460);
        G.drawString("Cantidad: "+Entregado,10,480);
        G.fillRect(200,460,largo_Entregado,40);
        
    }
    public static void main(String args[]){
        GraficaDeEstatus G=new GraficaDeEstatus();
        G.setBounds(0,0,700,600);
        G.setVisible(true);
        G.setLocationRelativeTo(null);
    }
}