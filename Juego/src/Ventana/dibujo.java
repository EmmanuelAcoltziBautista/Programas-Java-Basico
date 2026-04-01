package Ventana;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class dibujo{
   private int ancho,alto;
   private int escala=10;
   private JPanel panel;
  static int puntaje;
    private BufferedImage Imagen;
   public dibujo(JPanel panel){
        this.panel=panel;
        ancho=panel.getWidth();
        alto=panel.getHeight();
       
    }
public void dibujos(){
    Graphics2D g=(Graphics2D) panel.getGraphics();
g.clearRect(1, 1, alto-2, ancho-2);
g.fillRect(0, 0, 400,400);
g.setColor(new Color(255,0,0));
g.setColor(new Color(0,0,255));

}
int x,y;
public void DibujarPunto(int X,int Y){
if(puntaje==6){
JOptionPane.showMessageDialog(null,"Ganaste");
x=ancho/2+X*escala;
y=alto-50-Y*escala;
puntaje=0;
}
    try{
Imagen=ImageIO.read(getClass().getResourceAsStream("Cohete.png"));
}catch(Exception E){
}
Graphics2D g=(Graphics2D) panel.getGraphics();
g.setColor(new Color(0,0,0));
x=ancho/2+X*escala;
y=alto-50-Y*escala;
g.drawImage(Imagen, x-25, y-25, 50, 50, panel);
g.setColor(new Color(255,255,255));
g.fillOval(ancho/2, alto/2, 10, 10);
g.fillOval(ancho/2+100, alto/2, 10, 10);
g.fillOval(ancho/2-100, alto/2, 10, 10);
g.fillOval(ancho/2, alto/2+-100, 10, 10);
g.fillOval(ancho/2-100, alto/2-100, 10, 10);
g.fillOval(ancho/2+100, alto/2-100, 10, 10);
g.setColor(new Color(0,0,0));
if(x==ancho/2 && y==ancho/2 ){
puntaje=puntaje+1;
System.out.println(puntaje);
g.fillOval(ancho/2, alto/2, 10, 10);
}
if( x==ancho/2+100 && y==alto/2 ){
 puntaje=puntaje+1;
System.out.println(puntaje);   
g.fillOval(ancho/2+100, alto/2, 10, 10);
}
if( x==ancho/2-100 && y==alto/2){
puntaje=puntaje+1;
System.out.println(puntaje);
g.fillOval(ancho/2-100, alto/2, 10, 10);
}
    if(x==ancho/2 && y==alto/2-100){
puntaje=puntaje+1;
System.out.println(puntaje);    
g.fillOval(ancho/2, alto/2-100, 10, 10);
    }
if( x==ancho/2-100 && y==alto/2-100){
puntaje=puntaje+1;
System.out.println(puntaje);
g.fillOval(ancho/2-100, alto/2-100, 10, 10);
} 
if(x==ancho/2+100 && y==alto/2-100   ){
puntaje=puntaje+1;
System.out.println(puntaje);
g.fillOval(ancho/2+100, alto/2-100, 10, 10);
}


}
}