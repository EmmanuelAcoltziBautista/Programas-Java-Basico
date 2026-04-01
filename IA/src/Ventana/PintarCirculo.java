package Ventana;
import javax.swing.*;
import java.awt.*;
public class PintarCirculo {
private JPanel PANEL;
int ancho,alto;
    public PintarCirculo(JPanel PANEL){
this.PANEL=PANEL;
ancho=PANEL.getWidth();
alto=PANEL.getHeight();
    }
    public void pintar(){
    Graphics2D g=(Graphics2D)PANEL.getGraphics();
    g.setColor(new Color(0,0,0));
    g.fillRect(0, 0, ancho, alto);
   g.setColor(Color.magenta);
    for(int i=0;i<=200;i+=10){
     for(int e=0;e<=255;e++){
 //        g.setColor(new Color(0,255,0));
    g.drawLine(50, 400+50-i, 250-i, 400+50);
    g.drawLine(250+i,400+50,450,400+50-i);
    g.drawLine(50,250-i,50+i,50);
    g.drawLine(450-i,50,450,250-i);
    try{
    Thread.sleep(1);
    }catch(Exception E){}
    }}
    
    }
    
    public void pintar2(){
    Graphics2D g=(Graphics2D)PANEL.getGraphics();
    g.setColor(new Color(0,0,0));
    g.fillRect(0, 0, ancho, alto);
   //g.setColor(new Color(255,0,0));
    for(int i=0;i<=200;i+=10){
  //   for(int e=0;e<=255;e++){
         g.setColor(new Color(i,i,i));
    /*g.drawLine(50, 400+50-i, 250-i, 400+50);
    g.drawLine(250+i,400+50,450,400+50-i);
    */g.drawLine(250-i, 400+50, 50, 400+50-i);
    g.drawLine(450,400+50-i,250+i,400+50);
    
    g.drawLine(50,250-i,50+i,50);
    g.drawLine(450-i,50,450,250-i);
    try{
    Thread.sleep(1);
    }catch(Exception E){}
    //}
    }
    
    }
}
