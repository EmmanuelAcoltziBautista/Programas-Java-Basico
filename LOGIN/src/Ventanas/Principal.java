package Ventanas;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;
public class Principal extends JFrame{
private JPanel PANEL;
int i;
private JLabel label1,label2;
public Principal(){
setLayout(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setTitle("Instalando...");    

label1=new JLabel("Instalando...");
label1.setFont(new Font("Andale Mono",1,20));
label1.setForeground(new Color(0,255,0));
label1.setBounds(100,20,300,30);
add(label1);

label1=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
//label1.setFont(new Font("Andale Mono",1,20));
label1.setForeground(new Color(0,255,0));
label1.setBounds(100,150,300,30);
add(label1);



    getContentPane().setBackground(new Color(0,0,0));
    
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
    g.setColor(new Color(0,255,0));
   for(i=0;i<=250;i++){
    g.fillRect(50,100,i,30);
    
    try{
    Thread.sleep(10);
    }catch(Exception E){}
    if(i==250){
    OTRA O=new OTRA();
    O.setBounds(0,0,500,500);
    O.setLocationRelativeTo(null);
    O.setVisible(true);
    this.setVisible(false);
  }
   }
    }
     public static void main(String args[]){
        Principal P=new Principal();
    P.setBounds(0,0,400,250);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    }
}