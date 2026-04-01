package ventanas;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class GraficaDeMarcas extends JFrame implements ActionListener{
    private JLabel label1,label2,label3;
    String user="";
    String [] vector_marca_nombre=new String[8];
    int [] vector_marca_cantidad=new int[8];
    int Acer,Alienware,Apple,Asus,Brother,Dell,HP,Lenovo;
    public GraficaDeMarcas(){
    setLayout(null);
   
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    
    Login L=new Login();
    user=L.user;
    setTitle("Tecnico - Secion de "+user);
    
    label1=new JLabel("Grafica de marcas");
    label1.setForeground(new Color(255,255,255));
    label1.setFont(new Font("Andale Mono",1,30));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label2.setBounds(200,580,300,30);
    add(label2);
          
    label3=new JLabel();
    label3.setBounds(0,0,700,650);
    add(label3);
    
    ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
    Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label3.getWidth(),label3.getHeight(),Image.SCALE_DEFAULT));
    label3.setIcon(fondo);
    repaint();
    
    setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
    
    try{
    Connection cn=Conexion.conectar();
    String query="select marca,count(marca) as CantidadMarcas from equipos group by marca";
    PreparedStatement pst=cn.prepareStatement(query);
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        int posicion=0;
        do{
        vector_marca_nombre[posicion]=rs.getString(1);
        vector_marca_cantidad[posicion]=rs.getInt(2);
        if(vector_marca_nombre[posicion].equalsIgnoreCase("Acer")){
        Acer=vector_marca_cantidad[posicion];
        }
        else  if(vector_marca_nombre[posicion].equalsIgnoreCase("Alienware")){
        Alienware=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("Apple")){
        Apple=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("Asus")){
        Asus=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("Brother")){
        Brother=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("Dell")){
        Dell=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("HP")){
        HP=vector_marca_cantidad[posicion];
        }
        else if(vector_marca_nombre[posicion].equalsIgnoreCase("Lenovo")){
        Lenovo=vector_marca_cantidad[posicion];
        }
        posicion++;
        }while(rs.next());
    }
    
    }catch(Exception E){}
    repaint();
    }
    @Override
    public void actionPerformed(ActionEvent A){
    }
    @Override
    public void paint(Graphics G){
        super.paint(G);
        
        int total=Acer+Alienware+Apple+Asus+Brother+Dell+HP+Lenovo;
        
        int Acer1=Acer*360/total;
        int Alienware1=Alienware*360/total;
        int Apple1=Apple*360/total;
        int Asus1=Asus*360/total;
        int Brother1=Brother*360/total;
        int Dell1=Dell*360/total;
        int HP1=HP*360/total;
        int Lenovo1=Lenovo*360/total;
        
        //acer
        
        G.setColor(Color.magenta);
        G.fillArc(25,200,400,400,0,Acer1);
        G.fillRect(470,200,20,20);
        G.drawString(Acer+" de Acer",495,210);
        
        //Alienware
        
        G.setColor(new Color(0,255,0));
        G.fillArc(25,200,400,400,Acer1,Alienware1);
        G.fillRect(470,250,20,20);
        G.drawString(Alienware+" de Alienware",495,260);
  
        //Apple
        
        G.setColor(new Color(0,255,255));
        G.fillArc(25,200,400,400,Acer1+Alienware1,Apple1);
        G.fillRect(470,300,20,20);
        G.drawString(Apple+" de Apple",495,310);
        
        //Asus
        
        G.setColor(new Color(0,0,255));
        G.fillArc(25,200,400,400,Acer1+Alienware1+Apple1,Asus1);
        G.fillRect(470,350,20,20);
        G.drawString(Asus+" de Asus",495,360);
        
        //Brother
        
        G.setColor(new Color(255,255,255));
        G.fillArc(25,200,400,400,Acer1+Alienware1+Apple1+Asus1,Brother1);
        G.fillRect(470,400,20,20);
        G.drawString(Brother+" de Brother",495,410);
        
        //Dell
        
        G.setColor(new Color(221,194,131));
        G.fillArc(25,200,400,400,Acer1+Alienware1+Apple1+Asus1+Brother1,Dell1);
        G.fillRect(470,450,20,20);
        G.drawString(Dell+" de Dell",495,460);
     
        //lenovo
        G.setColor(new Color(244,70,17));
        G.fillArc(25,200,400,400,Acer1+Alienware1+Apple1+Asus1+Brother1+Dell1,Lenovo1);
        G.fillRect(470,500,20,20);
        G.drawString(Lenovo+" de Lenovo",495,510);
    }
    public static void main(String args[]){
    GraficaDeMarcas G=new GraficaDeMarcas();
    G.setBounds(0,0,700,650);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);
    }
}
