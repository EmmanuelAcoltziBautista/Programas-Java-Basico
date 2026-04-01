package ventana;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Secion extends JFrame implements ActionListener{
   private JLabel label1,label2,label3,label4;
   private JButton BOTON1,BOTON2;
   private JTextField TEXTO1;
   private JPasswordField TEXTO2;
    public Secion(){
   setTitle("Secion");
   setDefaultCloseOperation(EXIT_ON_CLOSE);
   setLayout(null);
   
   setIconImage(new ImageIcon(getClass().getResource("im2.png")).getImage());
   
   getContentPane().setBackground(new Color(255,0,0));
   
   //label
   
    label1=new JLabel("Secion");
 label1.setForeground(new Color(255,255,255));
    label1.setBounds(100,0,300,60);
   label1.setFont(new Font("Andale Mono",1,30));
    add(label1);
  
    //label2
    
    label2=new JLabel("Ingresa el usuario");
    label2.setForeground(new Color(255,255,255));
    label2.setFont(new Font("Andale Mono",0,15));
    label2.setBounds(10,80,200,60);
    add(label2);
    
    TEXTO1=new JTextField();
    TEXTO1.setHorizontalAlignment(JTextField.CENTER);
    TEXTO1.setForeground(new Color(255,0,0));
    TEXTO1.setFont(new Font("Andale Mono",1,15));
    TEXTO1.setBounds(160,90,230,30);
    add(TEXTO1);
    
    label3=new JLabel("Ingresa la contrasena");
    label3.setFont(new Font("Andale Mono",0,15));
    label3.setForeground(new Color(255,255,255));
    label3.setBounds(10,150,200,60);
    add(label3);
    
    TEXTO2=new JPasswordField();
    TEXTO2.setHorizontalAlignment(JPasswordField.CENTER);
    TEXTO2.setFont(new Font("Andale Mono",1,15));
    TEXTO2.setForeground(new Color(255,0,0));
    TEXTO2.setBounds(160,160,230,30);
    add(TEXTO2);
    
   
    BOTON1=new JButton("Ingresar");
    BOTON1.setBounds(150,230,100,30);
    BOTON1.addActionListener(this);
  BOTON1.setFont(new Font("Andale Mono",1,15));
    BOTON1.setForeground(new Color(255,0,0));
    BOTON1.setBackground(new Color(255,255,255));
    add(BOTON1);
   
    BOTON2=new JButton("Regresar");
    BOTON2.setFont(new Font("Andale Mono",1,15));
    BOTON2.setBounds(270,230,100,30);
    BOTON2.addActionListener(this);
    BOTON2.setBackground(new Color(255,255,255));
    BOTON2.setForeground(new Color(255,0,0));
    add(BOTON2);
    
    label4=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label4.setForeground(new Color(255,255,255));
    label4.setBounds(100,280,300,30);
    add(label4);
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
    try{
    if(A.getSource()==BOTON1){
        String NOMBRE=TEXTO1.getText().trim();
        String CONTRASENA=TEXTO2.getText().trim();
   if(NOMBRE.equals("admin") && CONTRASENA.equals("88888888")){
  Profesor P=new Profesor();    
P.setBounds(0,0,680,250);
P.setVisible(true);
P.setResizable(false);
P.setLocationRelativeTo(null);
this.setVisible(false);
   }else{
   JOptionPane.showMessageDialog(null,"LA CONTRASENA ES INCORRECTA");
   }
    }
    }catch(Exception E){
        JOptionPane.showMessageDialog(null,"Error!! "+E);
    }
    if(A.getSource()==BOTON2){
     Principal P=new Principal();
    P.setBounds(0,0,500,250);
    P.setVisible(true);
    P.setResizable(false);
    P.setLocationRelativeTo(null);
this.setVisible(false);
    }
    }
    public static void main(String args[]){
        Secion S=new Secion();
   S.setBounds(0,0,500,350);
   S.setVisible(true);
   S.setLocationRelativeTo(null);
    }
}
