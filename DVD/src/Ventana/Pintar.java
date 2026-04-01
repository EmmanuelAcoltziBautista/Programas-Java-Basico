
package Ventana;
/*
Creado por Emmanuel Acoltzi Bautista
Fecha de creacion: 20/11/2023
Correo electronico: basedeemma@gmail.com
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class Pintar {
    private JPanel PANEL;

    //varibles
    
    int ancho;
    int alto;
    int aleatorioY=0;
    int aleatorioX=0;
    int px=0;
    int py=0;
    int y=5;
    int tiempo=15;
    int tamanio=20;
    
//recibo panel
    public Pintar(JPanel PANEL){
    this.PANEL=PANEL;
    this.ancho=PANEL.getWidth();
    this.alto=PANEL.getHeight();
    }
    
    
    //dibujo

    public void Dibujar(){
    Graphics2D g=(Graphics2D)PANEL.getGraphics();
    
//numeros aleatorios
    Random r=new Random();
//ciclo infinito
    while(y>0){
   //establesco los numetos aleatorios
       aleatorioX=(int)(r.nextDouble()*400);
       aleatorioY=(int)(r.nextDouble()*400);
   
       /*
       para la posicion X
       */
       if(px<=aleatorioX){
    
            for(int i=px;i<=aleatorioX;i++){
        //esto es para el fondo de pantalla
                g.setColor(new Color(0,0,0));
                g.fillRect(0,0,ancho,alto);
           //es la pelotita
                g.setColor(new Color(255,0,0));
                px=px+1;
                System.out.println("px="+px);
                g.fillOval(px, py,tamanio,tamanio);
                //esto le da la animacion
                try{
                   Thread.sleep(tiempo);
               }catch(Exception E){}
            }
     
            
            //lo mismo pero si se pasa pues que regrese la pelotita
        }else if(px>=aleatorioX){
            
        for(int i=px;i>=aleatorioX;i--){
            
            //es el fondo de pantalla
                g.setColor(new Color(0,0,0));
                g.fillRect(0,0,ancho,alto);
                //la pelotita
                g.setColor(new Color(0,255,0));
                px=px-1;
                System.out.println("px="+px);
                g.fillOval(px, py,tamanio,tamanio);
               
                //la animacion
                try{
                   Thread.sleep(tiempo);
                }catch(Exception E){}
           
              }
        
             }
   
 
        /*
        para la posicion en Y
       */
        
               if(py<=aleatorioY){
    
         
                   
                   for(int i=py;i<=aleatorioY;i++){
                
                       //fondo de pantalla
                       g.setColor(new Color(0,0,0));
                g.fillRect(0,0,ancho,alto);
                //la pelotita
                g.setColor(new Color(255,0,0));
                py=py+1;
                System.out.println("py="+py);
                g.fillOval(px, py,tamanio,tamanio);
               
                //la animacion
                try{
                   Thread.sleep(tiempo);
               }catch(Exception E){}
            }
     
            
            //lo mismo por si es mayor que regrese
        }else if(py>=aleatorioY){
            
        for(int i=py;i>=aleatorioY;i--){
            //fondo de pantalla
                g.setColor(new Color(0,0,0));
                g.fillRect(0,0,ancho,alto);
                //la pelotita
                g.setColor(new Color(0,255,0));
                py=py-1;
                System.out.println("py="+py);
                g.fillOval(px, py,tamanio,tamanio);
               //la animacion
                
                try{
                   Thread.sleep(tiempo);
                }catch(Exception E){}
           
              }
        
             }
 
        
   
   
       }
    }
    
}
