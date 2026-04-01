/*
Autor:Emmanuel Acoltzi Bautista
Ubicacion:Mexico.Tlaxcala
Fecha:19/07/2023
correo electronico :basedeemma@gmail.com
correo electronico personal:emmaacoltzibautista@gmail.com
 */
package neurologia2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Principal extends JFrame implements ActionListener {
    
    private JLabel label1, label2, label5;
    private JButton BOTON1, BOTON2, BOTON3;
    
    public Principal() {
        setLayout(null);
        setTitle("NeuroLiberty");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        

Login lo=new Login();
String nombre=lo.Worker;
//        setIconImage(new ImageIcon(getClass().getResource("../Resources/icon.png")).getImage());
        
        label1 = new JLabel("¡Hola "+nombre+"¡");
        label1.setForeground(new Color(255, 255, 255));
        label1.setFont(new Font("Andale Mono", 1, 20));
        label1.setBounds(200, 10, 300, 30);
        add(label1);
        
        BOTON1 = new JButton("Prediccion neurologica");
        BOTON1.setHorizontalAlignment(JButton.CENTER);
        BOTON1.setBackground(new Color(255, 255, 255));
        BOTON1.setBounds(10, 80, 250, 30);
        BOTON1.addActionListener(this);
        add(BOTON1);
        
        BOTON2 = new JButton("Prediccion neurologica Excel");
        BOTON2.setHorizontalAlignment(JButton.CENTER);
        BOTON2.setBackground(new Color(255, 255, 255));
        BOTON2.setBounds(10, 130, 250, 30);
        BOTON2.addActionListener(this);
        add(BOTON2);
        
        BOTON3 = new JButton("Crear usuario");
        BOTON3.setHorizontalAlignment(JButton.CENTER);
        BOTON3.setBackground(new Color(255, 255, 255));
        BOTON3.setBounds(10, 180, 250, 30);
        BOTON3.addActionListener(this);
        add(BOTON3);
        
        /*
        label2 = new JLabel("Creado por Emmanuel Acoltzi Bautista");
        label2.setHorizontalAlignment(JLabel.CENTER);
        label2.setFont(new Font("Andale Mono", 1, 12));
        label2.setForeground(new Color(255, 255, 255));
        label2.setBounds(0, 230, 500, 30);
        add(label2);
        */
        label5 = new JLabel();
        label5.setBounds(0, 0, 500, 500);
        add(label5);
        
        ImageIcon im = new ImageIcon("src/Resources/fondo.jpg");
        Icon i = new ImageIcon(im.getImage().getScaledInstance(label5.getWidth(), label5.getHeight(), Image.SCALE_DEFAULT));
        label5.setIcon(i);
        
    }
    
    @Override
    public void actionPerformed(ActionEvent A) {
        if (A.getSource() == BOTON1) {
                    SwingUtilities.invokeLater(() -> new NeuroRitmoApp().setVisible(true));

             }
        if (A.getSource() == BOTON2) {
       SwingUtilities.invokeLater(() -> {
            new NeuroRitmoImportado().setVisible(true);
        });
   
        }
        if (A.getSource() == BOTON3) {
            
            
        CreateWorkers P = new CreateWorkers();
        P.setBounds(0, 0, 500, 400);
        P.setVisible(true);
        P.setLocationRelativeTo(null);
        this.setVisible(false);
        }
    }
    
    public static void main(String args[]) {
        Principal P = new Principal();
        P.setBounds(0, 0, 500, 400);
        P.setResizable(false);
        P.setLocationRelativeTo(null);
        P.setVisible(true);
    }
}
