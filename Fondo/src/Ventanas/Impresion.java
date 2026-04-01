/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ventanas;

/**
 *
 * @author windows
 */
import java.awt.*;
import javax.swing.*;
public class Impresion {
    private JPanel Panel;
   int ancho,alto;
   
  //int i;
    public Impresion(JPanel PANEL){
   this.Panel=PANEL;
   ancho=PANEL.getWidth();
   alto=PANEL.getHeight();
   }
   public void pintar(){
   Graphics2D G=(Graphics2D)Panel.getGraphics();
  int rojo=0;
  int i5=1;
   int verde=0;
  int azul=255;
  do{
   for(int i=0;i<=255;i++){
  try{
       G.setColor(new Color(rojo+i,verde+i,azul));
       G.fillRect(0, 0, ancho, alto);
      Thread.sleep(10);
      //System.out.println(i);
      if(i==255){
          pintar2();
      }
  }catch(Exception E){}}
   }while(i5<5);
  
   }
   public void pintar2(){
   Graphics2D G=(Graphics2D)Panel.getGraphics();
    int rojo1=255;
       int verde2=255;
       //int i1=255;
          for(int i1=0;i1<=255;i1++){
              
        //      System.out.println(i1);
              try{
       G.setColor(new Color(rojo1-i1,verde2-i1,255));
       G.fillRect(0, 0, ancho, alto);

       Thread.sleep(10);    
       }catch(Exception E){}}
   }
   }
   
