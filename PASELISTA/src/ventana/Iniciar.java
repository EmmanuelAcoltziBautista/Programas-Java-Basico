package ventana;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Iniciar extends JFrame implements ActionListener{
   private JLabel label1,label2,label3,label4;
   private JButton BOTON1;
   public Iniciar(){
   setLayout(null);
   setTitle("Pase de lista");
   setDefaultCloseOperation(EXIT_ON_CLOSE);
   
   setIconImage(new ImageIcon(getClass().getResource("im2.png")).getImage());
   
   label3=new JLabel("Pase de lista");
   label3.setFont(new Font("Andale Mono",1,25));
   label3.setHorizontalAlignment(JLabel.CENTER);
   label3.setBounds(100,0,300,30);
   add(label3);
   
   label1=new JLabel();
   label1.setBounds(50,20,350,250);
   add(label1);
   
   ImageIcon im=new ImageIcon("src/images/im2.png");
   Icon imagen=new ImageIcon(im.getImage().getScaledInstance(label1.getWidth(),label1.getHeight(),Image.SCALE_DEFAULT));
   label1.setIcon(imagen);
   repaint();
   
   label2=new JLabel();
   label2.setBounds(200,20,300,250);
   //add(label2);
   
   ImageIcon i=new ImageIcon("src/images/noasistio.png");
   Icon ima=new ImageIcon(i.getImage().getScaledInstance(label2.getWidth(),label2.getHeight(),Image.SCALE_DEFAULT));
   label2.setIcon(ima);
   repaint();
   
   
   BOTON1=new JButton("Iniciar");
//   BOTON1.setBackground(new Color(40));
   BOTON1.setBounds(150-30,350,200,30);
   BOTON1.addActionListener(this);
   add(BOTON1);
   
   label4=new JLabel("Creado por Emmanuel Acoltzi Bautista ©");
   label4.setBounds(100,400,300,30);
   add(label4);
   
   getContentPane().setBackground(new Color(155,155,255));
   
   }
    @Override
    public void actionPerformed(ActionEvent A){
        if(A.getSource()==BOTON1){
              Principal P=new Principal();
    P.setBounds(0,0,500,250);
    P.setVisible(true);
    P.setLocationRelativeTo(null);
    P.setResizable(false);
        this.setVisible(false);
        }
    }
    public static void main(String args[]){
    Iniciar i=new Iniciar();
    i.setBounds(0,0,500,500);
    i.setLocationRelativeTo(null);
    i.setResizable(false);
    i.setVisible(true);
    }
}
