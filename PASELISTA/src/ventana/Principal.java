package ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Principal extends JFrame implements ActionListener{
private JMenuBar BAR;
private JMenu MENU1,MENU2,MENU3;
private JMenuItem item1,item2,item3,item4,item5;
    private JLabel label1,label2;
private JButton BOTON1,BOTON2;
    public Principal(){
setLayout(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setTitle("Principal");

setIconImage(new ImageIcon(getClass().getResource("im2.png")).getImage());

BAR=new JMenuBar();
 BAR.setFont(new Font("Andale Mono",1,15));
 BAR.setForeground(new Color(255,255,255));
 BAR.setBackground(new Color(0,200,255));
 setJMenuBar(BAR);
 
 MENU1=new JMenu("OPCIONES");
 MENU1.setFont(new Font("Andale Mono",1,13));
 MENU1.setForeground(new Color(255,255,255));
 BAR.add(MENU1);
 
 MENU2=new JMenu("ACERCA DE");
 MENU2.setFont(new Font("Andale Mono",1,13));
 MENU2.setForeground(new Color(255,255,255));
 BAR.add(MENU2);
 
 MENU3=new JMenu("FUNCION");
 MENU3.setFont(new Font("Andale Mono",1,13));
 MENU3.setForeground(new Color(255,255,255));
// BAR.add(MENU3);
 
 item3=new JMenuItem("Programa");
 item3.setBackground(new Color(255,255,255));
 item3.setForeground(new Color(255,0,0));
 item3.addActionListener(this);
 MENU3.add(item3);
 
 item1=new JMenuItem("CERRAR");
 item1.addActionListener(this);
 item1.setForeground(new Color(255,0,0));
 item1.setBackground(new Color(255,255,255));
 MENU1.add(item1);
 
 item2=new JMenuItem("EL PROGRAMA");
 item2.setBackground(new Color(255,255,255));
 item2.setForeground(new Color(255,0,0));
 item2.addActionListener(this);
 MENU2.add(item2);
 
 item4=new JMenuItem("EL CREADOR");
 item4.setBackground(new Color(255,255,255));
 item4.setForeground(new Color(255,0,0));
 item4.addActionListener(this);
 MENU2.add(item4);
 

//fondo
getContentPane().setBackground(new Color(0,200,255));

//label

    label1=new JLabel("Elige una opcion por favor");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,0,300,60);
    add(label1);
    
    BOTON1=new JButton("Alumno");
    BOTON1.setBackground(new Color(0,0,255));
    BOTON1.setFont(new Font("Andale Mono",1,17));
    BOTON1.setBounds(10,80,100,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    BOTON2=new JButton("Profesor");
    BOTON2.setBounds(150,80,120,30);
    BOTON2.setFont(new Font("Andale Mono",1,17));
    BOTON2.setBackground(new Color(0,0,255));
    BOTON2.addActionListener(this);
    add(BOTON2);

    label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
    label2.setBounds(100,130,300,30);
    add(label2);
    
}
@Override
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
     Alumno E = new Alumno();
    E.setBounds(0,0,500,390);
    E.setVisible(true);
    E.setLocationRelativeTo(null);
    E.setResizable(false);
    this.setVisible(false);
}
if(A.getSource()==BOTON2){
      Secion S=new Secion();
   S.setBounds(0,0,500,350);
   S.setVisible(true);
   S.setResizable(false);
   S.setLocationRelativeTo(null);
this.setVisible(false);
}
   if(A.getSource()==item3){
       JOptionPane.showMessageDialog(null,"Una vez que hayas dado click en obtener lista"+
               "\n se recomienda que despues des click en vaciar lista"+
               "\n una vez que despues se haya descargado el archivo PDF");
   }
   if(A.getSource()==item1){
       System.exit(0);
   }
   if(A.getSource()==item2){
       JOptionPane.showMessageDialog(null,"\n PASE DE LISTA VERSION 1.0"+
               "\n "+
               "\n   *    *   *"+
               "\n *ESOFT*"+
               "\n   *    *   *"+
               "\n"+
               "\n TODOS LOS DERECHOS RESERVADOS 2022");
   }
   if(A.getSource()==item4){
       JOptionPane.showMessageDialog(null,"EL CREADOR DEL PROGRAMA ES EMMANUEL ACOLTZI BAUTISTA TEL:2462141581");
   }
}
public static void main(String args[]){
    Principal P=new Principal();
    P.setBounds(0,0,500,250);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
}    
}
