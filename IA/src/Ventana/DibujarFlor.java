package Ventana;
import javax.swing.*;
import java.awt.*;
public class DibujarFlor {
    private JPanel PANEL;
    int ancho,alto;
    int escala=100;
    int largo=10;
    public DibujarFlor(JPanel PANEL){
    this.PANEL=PANEL;
    ancho=PANEL.getWidth();
    alto=PANEL.getHeight();
    }
public void Pintar(){
Graphics2D g=(Graphics2D)PANEL.getGraphics();
g.setColor(new Color(22,22,29));
g.fillRect(0, 0, ancho, alto);
g.setColor(new Color(255,255,255));
for(int i=0+escala;i<=80+escala;i+=10){
    g.drawRect(ancho/2, i, largo, largo);
}
for(int i=0;i<=40;i+=10){
    g.drawRect(ancho/2+i, 40+escala, largo, largo);
    g.drawRect(ancho/2-i, 40+escala, largo, largo);

}
for(int i=0;i<=20;i+=10){
    g.drawRect(ancho/2-30,30+i+escala,largo,largo);
    g.drawRect(ancho/2+30,30+i+escala,largo,largo);
}
for(int i=0;i<=20;i+=10){
g.drawRect(((ancho/2-10)+i),10+escala,largo,largo);
}

for(int i=0;i<=20;i+=10){
g.drawRect(((ancho/2-10)+i),70+escala,largo,largo);
}


g.drawLine(ancho/2+10, 0+escala, ancho/2+20, 10+escala);
g.drawLine(ancho/2, 0+escala, ancho/2-10, 10+escala);
g.drawLine(ancho/2+10, 30+escala, ancho/2+20, 20+escala);
g.drawLine(ancho/2, 30+escala, ancho/2-10, 20+escala);


g.drawLine(ancho/2+10, 30+escala, ancho/2+20, 40+escala);
g.drawLine(ancho/2, 30+escala, ancho/2-10, 40+escala);
g.drawLine(ancho/2+10, 60+escala, ancho/2+20, 50+escala);
g.drawLine(ancho/2, 60+escala, ancho/2-10, 50+escala);



g.drawLine(ancho/2+10, 60+escala, ancho/2+20, 70+escala);
g.drawLine(ancho/2, 60+escala, ancho/2-10, 70+escala);
g.drawLine(ancho/2+10, 90+escala, ancho/2+20, 80+escala);
g.drawLine(ancho/2, 90+escala, ancho/2-10, 80+escala);



g.drawLine(ancho/2+20, 20+escala, ancho/2+30, 30+escala);
g.drawLine(ancho/2-10, 20+escala, ancho/2-20, 30+escala);
g.drawLine(ancho/2+30, 60+escala, ancho/2+20, 70+escala);
g.drawLine(ancho/2-10, 70+escala, ancho/2-20, 60+escala);


g.drawLine(ancho/2-10, 40+escala, ancho/2-20, 30+escala);
g.drawLine(ancho/2-30, 30+escala, ancho/2-40, 40+escala);
g.drawLine(ancho/2-10, 50+escala, ancho/2-20, 60+escala);
g.drawLine(ancho/2-40, 50+escala, ancho/2-30, 60+escala);


g.drawLine(ancho/2+20, 40+escala, ancho/2+30, 30+escala);
g.drawLine(ancho/2+40, 30+escala, ancho/2+50, 40+escala);
g.drawLine(ancho/2+20, 50+escala, ancho/2+30, 60+escala);
g.drawLine(ancho/2+40, 60+escala, ancho/2+50, 50+escala);


}
}

