package Ventanas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class OTRA extends JFrame implements ActionListener{
    private JLabel label1;
    public OTRA(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setTitle("En curso...");
    getContentPane().setBackground(new Color(0,0,0));
    
    label1=new JLabel("En curso...");
    label1.setForeground(new Color(0,255,0));
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,10,300,30);
    add(label1);
    
    }
    @Override
 
    public void paint(Graphics g){
        super.paint(g);
        g.setColor(new Color(0,255,0));
        for(int i=100;i<=500;i+=25){
        g.drawString("public class "+i+"{}", 50,i);
        try{
    Thread.sleep(50);
    }catch(Exception E){
    }
        }
    
    }
    @Override
    public void actionPerformed(ActionEvent A){}
    public static void main(String args[]){
    OTRA O=new OTRA();
    O.setBounds(0,0,500,500);
    O.setLocationRelativeTo(null);
    O.setVisible(true);
    }
}