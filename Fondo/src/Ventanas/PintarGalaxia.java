package Ventanas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PintarGalaxia {
    private JPanel PANEL;
    int ancho,alto;
    public PintarGalaxia(JPanel PANEL){
    this.PANEL=PANEL;
    ancho=PANEL.getWidth();
    alto=PANEL.getHeight();
    }
public void Pintar(){
    Graphics2D g=(Graphics2D)PANEL.getGraphics();
g.setColor(new Color(0,0,0));
g.fillRect(0, 0, ancho, alto);
g.setColor(new Color(255,255,255));
for(int i=0;i<=180;i++){
    int x=i+(ancho/2);
    int x1=i+(ancho/2)-180;
double rads=i*Math.PI/180;
double sen=Math.sin(rads)*100;
int seno=(int)sen;
try{
  //  g.drawLine(x, (alto/2)+seno+10, x, (alto/2)+ seno);
    g.drawLine(x1, ((alto/2)-20)-seno+10, x1, ((alto/2)-20)- seno);
    g.drawLine(x1, ((alto/2)+20)-seno+10, x1, ((alto/2)+20)- seno);
        //System.out.println(e);
    
    Thread.sleep(10);
}catch(Exception E){}

}

for(int i=0;i<=180;i++){
    int x=i+(ancho/2);
    int x1=i+(ancho/2)-180;
double rads=i*Math.PI/180;
double sen=Math.sin(rads)*100;
int seno=(int)sen;
try{
    g.drawLine(x-25, ((alto/2)+5)+seno+10, x-25, ((alto/2)+5)+ seno);
    g.drawLine(x-25, ((alto/2)+45)+seno+10, x-25, ((alto/2)+45)+ seno);

    /*    g.drawLine(x1-20, ((alto/2)-20)-seno+10, x1-20, ((alto/2)-20)- seno);
  */      //System.out.println(e);
    
    Thread.sleep(10);
}catch(Exception E){}

}


}
}
