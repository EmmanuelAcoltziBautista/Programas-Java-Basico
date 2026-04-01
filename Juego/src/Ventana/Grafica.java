package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.border.LineBorder;
public class Grafica extends JFrame implements KeyListener{
    private JPanel panel;
    private JButton BOTON1,BOTON2,BOTON3,BOTON4;
int izquierda;
int derecha;
int arriba;
int abajo;
        
int X;
int Y;

    public Grafica(){
    setLayout(null);
    addKeyListener(this);
    setFocusable(true);
    setTitle("Juego");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    panel=new JPanel();
    panel.setBackground(new Color(0,0,0));
    panel.setBorder(new LineBorder(new Color(0,0,0)));
    panel.setBounds(10,10,400,400);
    add(panel);
  
    
    }
  @Override
    public void keyTyped(KeyEvent e) {
      if(e.getKeyChar()=='w' || e.getKeyChar()=='W' || e.getExtendedKeyCode()==KeyEvent.VK_DOWN){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X, Y+1);
         X=X;
         Y=Y+1;
   //panel.setBackground(new Color(0,0,0));
    }
     if(e.getKeyChar()=='a' || e.getKeyChar()=='A' || e.getExtendedKeyCode()==KeyEvent.VK_LEFT){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X-1, Y);
     X=X-1;
         Y=Y;
    //      panel.setBackground(new Color(0,0,0));
    }
      if(e.getKeyChar()=='d' || e.getKeyChar()=='D' || e.getExtendedKeyCode()==KeyEvent.VK_RIGHT){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X+1, Y);
     X=X+1;
         Y=Y;
      }
       if(e.getKeyChar()=='s' || e.getKeyChar()=='S' || e.getExtendedKeyCode()==KeyEvent.VK_UP){
      
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X, Y-1);
     X=X;
         Y=Y-1;
  
       }
    }

    @Override
    public void keyPressed(KeyEvent e) {
      if(e.getExtendedKeyCode()==KeyEvent.VK_UP){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X, Y+1);
         X=X;
         Y=Y+1;
   //panel.setBackground(new Color(0,0,0));
    }
     if(e.getExtendedKeyCode()==KeyEvent.VK_LEFT){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X-1, Y);
     X=X-1;
         Y=Y;
    //      panel.setBackground(new Color(0,0,0));
    }
      if(e.getExtendedKeyCode()==KeyEvent.VK_RIGHT){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X+1, Y);
     X=X+1;
         Y=Y;
      }
       if(e.getExtendedKeyCode()==KeyEvent.VK_DOWN){
         
        dibujo d=new dibujo(this.panel);
        d.dibujos();
         d.DibujarPunto(X, Y-1);
     X=X;
         Y=Y-1;
  
       } 
    }

    @Override
    public void keyReleased(KeyEvent e) {
      }
    public static void main(String args[]){
    Grafica GR=new Grafica();
    GR.setBounds(0,0,600,600);
    GR.setLocationRelativeTo(null);
    GR.setVisible(true);
    }


}
