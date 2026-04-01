package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Colores extends JFrame implements ActionListener{
  private JTextArea AREA1;
  private JLabel label1,label2,label3;
  private JComboBox COMBO1,COMBO2,COMBO3;
   private JButton BOTON1;
   public Colores(){
   setLayout(null);

	setDefaultCloseOperation(EXIT_ON_CLOSE);

 setTitle("COLORES");
  //etiqueta1
 
  label1=new JLabel("ROJO");
   label1.setBounds(10,10,100,10);
     add(label1);

//combo2

    COMBO1= new JComboBox();
        COMBO1.setBounds(120,10,50,30);
             for(int i=0; i<=255;i++){
                COMBO1.addItem(String.valueOf(i));
                  } 
                   add(COMBO1);
  //etiqueta2
 
  label2=new JLabel("VERDE");
   label2.setBounds(10,50,100,10);
     add(label2);

//combo2

    COMBO2= new JComboBox();
        COMBO2.setBounds(120,50,50,30);
             for(int i=0; i<=255;i++){
                COMBO2.addItem(String.valueOf(i));
                  } 
                   add(COMBO2);
  //etiqueta3
 
  label3=new JLabel("AZUL");
   label3.setBounds(10,90,100,10);
     add(label3);

//combo3

    COMBO3= new JComboBox();
        COMBO3.setBounds(120,90,50,30);
             for(int i=0; i<=255;i++){
                COMBO3.addItem(String.valueOf(i));
                  } 
                   add(COMBO3);

         //setIconImage(new ImageIcon(getClass().getResource("images/ico.png")).getImage());

//BOTON
  
     BOTON1=new JButton("FIJAR");
        BOTON1.setBounds(10,130,100,60);
          add(BOTON1);
             BOTON1.addActionListener(this);

	

	AREA1=new JTextArea();
	AREA1.setEditable(false);
	AREA1.setBounds(50,230,100,60);
	add(AREA1);
  }

 public void actionPerformed(ActionEvent A){
  if(A.getSource()==BOTON1){
          String CAD1= COMBO1.getSelectedItem().toString();
          String CAD2= COMBO2.getSelectedItem().toString();
          String CAD3= COMBO3.getSelectedItem().toString();
           int ROJO=Integer.parseInt(CAD1);
           int VERDE=Integer.parseInt(CAD2);
           int AZUL=Integer.parseInt(CAD3);
      //        Color COLOR1= new Color(ROJO,VERDE,AZUL);
                       AREA1.setBackground(new Color(ROJO,VERDE,AZUL));
                       int suma=ROJO+VERDE+AZUL;
//                       double div=127.5;
                       
                       if(suma>0 && suma<=85){
                       JOptionPane.showMessageDialog(null,"Oscuro");
                           
                       }else if(suma>85 && suma<=382.5){
                       JOptionPane.showMessageDialog(null,"Opaco");
                       }else if(suma>382.5){
                       JOptionPane.showMessageDialog(null,"Claro");
                       
                       }
  }
    }
 public static void main(String args[]){
   Colores Color1=new Colores();
     Color1.setBounds(0,0,500,500);
       Color1.setVisible(true);
          Color1.setResizable(false);
            Color1.setLocationRelativeTo(null);
         }
}
