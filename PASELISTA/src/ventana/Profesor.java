package ventana;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class Profesor extends JFrame implements ActionListener{
 private JLabel label1,label2;
private JButton BOTON1,BOTON2,BOTON3;
private JTextArea AREA;
private JScrollPane DESPLAZAR;
private JMenuBar BAR;
private JMenu MENU1,MENU2,MENU3;
private JMenuItem item1,item2,item3,item4,item5;
public Profesor(){
 setLayout(null);
 setTitle("Profesor");
 setDefaultCloseOperation(EXIT_ON_CLOSE);
 
 setIconImage(new ImageIcon(getClass().getResource("im2.png")).getImage());
 
 BAR=new JMenuBar();
 BAR.setFont(new Font("Andale Mono",1,15));
 BAR.setForeground(new Color(255,255,255));
 BAR.setBackground(new Color(255,0,0));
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
 BAR.add(MENU3);
 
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
 
 //label
 
 getContentPane().setBackground(new Color(255,0,0));
 
    label1=new JLabel("Profesor");
 label1.setFont(new Font("Andale Mono",1,30));
 label1.setForeground(new Color(255,255,255));
    label1.setBounds(100,0,200,60);
    add(label1);
    
 //boton
 
    BOTON1=new JButton("Obtener lista");
    BOTON1.setFont(new Font("Andale Mono",1,15));
    BOTON1.setBackground(new Color(255,255,255));
    BOTON1.setForeground(new Color(255,0,0));
    BOTON1.setBounds(10,80,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);


//vaciar lista

BOTON2=new JButton("Vaciar lista");
BOTON2.setFont(new Font("Andale Mono",1,15));
BOTON2.setBackground(new Color(255,255,255));
BOTON2.setForeground(new Color(255,0,0));
BOTON2.setBounds(230,80,200,30);
BOTON2.addActionListener(this);
add(BOTON2);

BOTON3=new JButton("Principal");
BOTON3.setFont(new Font("Andale Mono",1,15));
BOTON3.setForeground(new Color(255,0,0));
BOTON3.setBackground(new Color(255,255,255));
BOTON3.setBounds(450,80,200,30);
BOTON3.addActionListener(this);
add(BOTON3);

label2=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
label2.setForeground(new Color(255,255,255));
label2.setBounds(150,130,300,30);
add(label2);

 }

@Override
    public void actionPerformed(ActionEvent A){
Documento B=new Documento();
   if(A.getSource()==BOTON1){

B.LISTA();
   }
  
   try{
   if(A.getSource()==BOTON2){
     
B.VACIAR();
   }
   }catch(Exception E){
   JOptionPane.showMessageDialog(null,"Error"+E);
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
   if(A.getSource()==BOTON3){
         Principal P=new Principal();
    P.setBounds(0,0,500,250);
    P.setVisible(true);
    P.setResizable(false);
    P.setLocationRelativeTo(null);
    this.setVisible(false);
   }
    }
public static void main(String args[]){
Profesor P=new Profesor();    
P.setBounds(0,0,680,250);
P.setVisible(true);
P.setLocationRelativeTo(null);
}    
}