package ventanas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class AcercaDe extends JFrame implements ActionListener{
    String user="";
    private JLabel label1,label2,label3;
    public AcercaDe(){
        setLayout(null);
        
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        
        Login L=new Login();
        user=L.user;
        
        setTitle("Acerca de - Secion de "+user);
        
        label1=new JLabel("Sistema creado por Emmanuel Acoltzi Bautista ");
        label1.setFont(new Font("Andale Mono",1,15));
        label1.setForeground(new Color(255,255,255));
        label1.setBounds(100,20,400,60);
        add(label1);
        
        label3=new JLabel("Telefono:2462141581");
        label3.setFont(new Font("Andale Mono",1,15));
        label3.setForeground(new Color(255,255,255));
        label3.setBounds(180,100,400,60);
        add(label3);
        
        label2=new JLabel();
        label2.setBounds(0,0,500,250);
        add(label2);
        
        ImageIcon im=new ImageIcon("src/images/wallpaperPrincipal.jpg");
        Icon fondo=new ImageIcon(im.getImage().getScaledInstance(label2.getWidth(),label2.getHeight(),Image.SCALE_DEFAULT));
        label2.setIcon(fondo);
        repaint();
        
        setIconImage(new ImageIcon(getClass().getResource("icon.png")).getImage());
        
    }
    @Override
    public void actionPerformed(ActionEvent A){}
    public static void main(String args[]){
        AcercaDe A=new AcercaDe();
        A.setBounds(0,0,500,250);
        A.setVisible(true);
        A.setResizable(false);
        A.setLocationRelativeTo(null);
    }
}
