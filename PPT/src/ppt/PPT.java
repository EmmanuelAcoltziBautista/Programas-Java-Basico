package ppt;
import java.util.*;
public class PPT {
/*
    Creado por Emmanuel Acoltzi Bautista
    Fecha de creacion: 28/11/2023
    Correo: basedeemma@gmail.com
    */
   
    public static void main(String[] args) {
        
    Scanner ENTRADA=new Scanner(System.in);
    float NUMERO;
    NUMERO=(float)Math.random();
  //      System.out.println(NUMERO);
    
        String salida="";
        System.out.println("1=tijera 2=papel 3=piedra");
        int n=ENTRADA.nextInt();
        
        if(NUMERO<=0.33){
    salida="PIEDRA";
    }else if(NUMERO>0.33 && NUMERO <=0.66){
    salida="PAPEL";
    }else{
    salida="TIJERA";
    }
    String resultado="";
//        System.out.println(salida);
        if(n==1 && salida.equals("PIEDRA"))
        {
        resultado="perdiste";
        }
        else if(n==3 && salida.equals("PAPEL")){
        resultado="perdiste";
        }
        else if(n==2 && salida.equals("TIJERA")){
        resultado="perdiste";
        }else{
        resultado="Ganaste";
        }
        
    System.out.println(resultado);
        
    }
    
}
