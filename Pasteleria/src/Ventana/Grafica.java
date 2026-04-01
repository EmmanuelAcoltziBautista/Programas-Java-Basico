package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
public class Grafica extends JFrame implements ActionListener{
private JLabel label1;
int tl,Q,C,HC,CM;
String [] vector_nombre_pastel=new String[5];
int [] vector_pastel_cantidad=new int[5];
private JButton BOTON1;
    public Grafica(){
        setLayout(null);
        
        setIconImage(new ImageIcon(getClass().getResource("pas.png")).getImage());
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        setTitle("Grafica de ventas");
        
        getContentPane().setBackground(new Color(0,0,0));
        
     label1=new JLabel("Grafica de ventas");
     label1.setForeground(new Color(255,255,255));
     label1.setFont(new Font("Andale Mono",1,20));
     label1.setBounds(100,10,300,30);
     add(label1);
        
     try{
     Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/IL_CIOCCOLATO","root","");
     String query="select TIPO_PASTEL,count(TIPO_PASTEL) as Total from VENDIDOS group by TIPO_PASTEL;";
     PreparedStatement pst=cn.prepareStatement(query);
     ResultSet rs=pst.executeQuery();
     if(rs.next()){
         int pocicion=0;
         do{
             vector_nombre_pastel[pocicion]=rs.getString(1);
             vector_pastel_cantidad[pocicion]=rs.getInt(2);
             if(vector_nombre_pastel[pocicion].equalsIgnoreCase("Tres Leches")){
             tl=vector_pastel_cantidad[pocicion];
             }
             else if(vector_nombre_pastel[pocicion].equalsIgnoreCase("Queso")){
             Q=vector_pastel_cantidad[pocicion];
             }
             else if(vector_nombre_pastel[pocicion].equalsIgnoreCase("CafÃ©")){
             C=vector_pastel_cantidad[pocicion];
             }
             else if(vector_nombre_pastel[pocicion].equalsIgnoreCase("Hechizo de Chocolate")){
            HC=vector_pastel_cantidad[pocicion];
             }
             else if(vector_nombre_pastel[pocicion].equalsIgnoreCase("Choco Magnum")){
             CM=vector_pastel_cantidad[pocicion];
             }
             pocicion++;
         }while(rs.next());
     }
     }catch(SQLException E){
     System.err.println(E);
     }
     repaint();
     
     BOTON1=new JButton("Actualizar");
     BOTON1.setBounds(200,420,200,30);
     BOTON1.addActionListener(this);
     add(BOTON1);
     
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1)
   {
   this.dispose();
    Grafica G=new Grafica();
    G.setBounds(0,0,600,500);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);  
   }
    }
   @Override
    public void paint(Graphics G){
        super.paint(G);
        int total=tl+Q+HC+CM+C;
        int TresLeches=tl*360/total;
        int Queso=Q*360/total;
        int Cafe=C*360/total;
        int HechizodeChocolate=HC*360/total;
        int Choco=CM*360/total;
        G.setColor(new Color(255,0,0));
        G.fillArc(10,80,300,300,0,TresLeches);
        G.fillRect(420,100,20,20);
        G.drawString(tl+" Tres Leches",440,115);
        
        
        
        G.setColor(new Color(0,255,0));
        G.fillArc(10,80,300,300,TresLeches,Queso);
        G.fillRect(420,140,20,20);
        G.drawString(Q+" Queso",440,155);
        
        G.setColor(new Color(0,0,255));
        G.fillArc(10,80,300,300,TresLeches+Queso,Cafe);
        G.fillRect(420,180,20,20);
        G.drawString(C+"Café",440,195);
        
        
        G.setColor(Color.yellow);
        G.fillArc(10,80,300,300,TresLeches+Queso+Cafe,HechizodeChocolate);
        G.fillRect(420,220,20,20);
        G.drawString(HC+" Hechizo de chocolate",440,235);
        
        G.setColor(Color.orange);
        G.fillArc(10,80,300,300,TresLeches+Queso+Cafe+HechizodeChocolate,Choco);
        G.fillRect(420,260,20,20);
        G.drawString(CM+" Choco Magnum",440,275);
        
    }
    public static void main(String args[]){
    Grafica G=new Grafica();
    G.setBounds(0,0,600,500);
    G.setVisible(true);
    G.setResizable(false);
    G.setLocationRelativeTo(null);
    }
}
