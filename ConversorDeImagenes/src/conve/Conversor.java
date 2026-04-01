package conve;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Scanner;
import javax.imageio.ImageIO;

public class Conversor {
BufferedImage imagen=null;
 
Scanner Entrada=new Scanner(System.in);
        
   public void Convers(){
       String entradaimagen;
entradaimagen=Entrada.nextLine(); 
       try{
            File ArchivoFile=new File("C://Users/windows/Desktop/InfinitySolutions/icon.jpg");
            imagen=ImageIO.read(ArchivoFile);
            System.out.println("leido");
            ImageIO.write(imagen, "ico", new File("C://Users/windows/Desktop/InfinitySolutions/icon.ico"));
            System.out.println("escrito");
        }catch(Exception E){
           System.out.println(E);
        }
   }
   public static void main(String args[]){
 new Conversor().Convers();
 }
   }
    
