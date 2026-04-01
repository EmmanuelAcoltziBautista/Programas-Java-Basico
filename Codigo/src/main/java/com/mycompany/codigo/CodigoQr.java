/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.codigo;



//import com.sun.javafx.iio.ImageStorage.ImageType;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.io.*;
public class CodigoQr extends JFrame implements ActionListener{
    private JLabel label1,label2;
    private JButton BOTON1;
    private JTextField TEXTO1;
    FileOutputStream fos;
    ByteArrayOutputStream d;
    public CodigoQr(){
        setLayout(null);
    setTitle("Codigo QR");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    label1=new JLabel("Escribe para generar un codigo");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,10,200,30);
    add(label1);
    
    TEXTO1=new JTextField();
    TEXTO1.setFont(new Font("Andale Mono",1,20));
    TEXTO1.setBounds(100,80,200,30);
    add(TEXTO1);
   
    

    
    label2=new JLabel();
    label2.setBounds(10,130,300,300);
    add(label2);
    
    BOTON1=new JButton("Guargar QR");
    BOTON1.setBounds(100,460,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    
TEXTO1.addKeyListener(new KeyListener(){
      //  @Override
        public void keyTyped(KeyEvent e) {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        //@Override
        public void keyPressed(KeyEvent e) {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public void keyReleased(KeyEvent e) {
          //  throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
          String TEXTO=TEXTO1.getText();
         if(TEXTO.length()==0){
             return;
         }else{
         d=QRCode
         
         }
        }

     
    
});
    }    
@Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
        JFileChooser ch=new JFileChooser();
       int rpt= ch.showSaveDialog(label2);
       if(rpt==JFileChooser.APPROVE_OPTION){
       try{
       String ruta=ch.getSelectedFile().getAbsolutePath()+".png";
       fos=new FileOutputStream(ruta);
       fos.write(d.toByteArray());
       fos.flush();
       fos.close();
       JOptionPane.showMessageDialog(null,"Archivo guardado");
       }catch(Exception E){}
       }
    }
    }
    public static void main(String[] args) {
        CodigoQr C=new CodigoQr();
        C.setBounds(0,0,500,600);
        C.setVisible(true);
        C.setLocationRelativeTo(null);
        C.setResizable(false);
    }
}