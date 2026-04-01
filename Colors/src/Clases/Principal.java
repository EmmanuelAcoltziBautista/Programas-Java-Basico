/*
Creado por: Emmanuel Acoltzi Bautista
Fecha de creacion: 21/10/2023 
Correo electronico: basedeemma@gmail.com
 */
package Clases;

import java.util.*;

public class Principal {

    public static void main(String args[]) {

        //variables
        Scanner ENTRADA = new Scanner(System.in);
        String Guardado[] = new String[4];
        String Decicion;
        String resultado1="";
        String contenedor = "";
        String Sexagesimal;

//entrada de decicion
        System.out.print("1=Sexagesimal to RGB or 2=RGB to Sexagesimal: ");
        Decicion = ENTRADA.nextLine();

//Decicion
        if (Decicion.equals("1")) {        //sexa to rgb

            //entrada
            System.out.println("");
            System.out.print("Sexagesimal: ");
            Sexagesimal = ENTRADA.nextLine().trim();

//obtengo la cantidad de caracteres
            int cantidad = Sexagesimal.length();

            //creo un for para que obtenga caracter por caracter
            for (int i = 0; i <= cantidad - 1; i++) {
                contenedor = contenedor + Sexagesimal.substring(i, i + 1);
                //      System.out.println(contenedor);

                //cuando i llegue a ese valor
                if (i == 1) {
//que lo guarde en la primera posicion
                    Guardado[1] = contenedor;
                    contenedor = "";
                } else if (i == 3) {
//            en la segunda posicion
                    Guardado[2] = contenedor;
                    contenedor = "";
                } else if (i == 5) {
                    //tercera pocicion
                    Guardado[3] = contenedor;
                    contenedor = "";
                }

            }
            int valor1=0,valor2=0;
            for(int i=1;i<=3;i++){
            String extraccion1=Guardado[i].substring(0,1);
            String extraccion2=Guardado[i].substring(1,2);
            
            if(extraccion1=="0"){
            valor1=0;
            }else if(extraccion1.equalsIgnoreCase("1")){
            valor1=1;
            }
            else if(extraccion1.equalsIgnoreCase("2")){
            valor1=2;
            }
            else if(extraccion1.equalsIgnoreCase("3")){
            valor1=3;
            }
            else if(extraccion1.equalsIgnoreCase("4")){
            valor1=4;
            }
            else if(extraccion1.equalsIgnoreCase("5")){
            valor1=5;
            }
            else if(extraccion1.equalsIgnoreCase("6")){
            valor1=6;
            }
            else if(extraccion1.equalsIgnoreCase("7")){
            valor1=7;
            }
            else if(extraccion1.equalsIgnoreCase("8")){
            valor1=8;
            }
            else if(extraccion1.equalsIgnoreCase("9")){
            valor1=9;
            }
            else if(extraccion1.equalsIgnoreCase("A")){
            valor1=10;
            }
            else if(extraccion1.equalsIgnoreCase("B")){
            valor1=11;
            }
            else if(extraccion1.equalsIgnoreCase("C")){
            valor1=12;
            }
            else if(extraccion1.equalsIgnoreCase("D")){
            valor1=13;
            }
            else if(extraccion1.equalsIgnoreCase("E")){
            valor1=14;
            }
            else if(extraccion1.equalsIgnoreCase("F")){
            valor1=15;
            }
            
            
            if(extraccion2=="0"){
            valor2=0;
            }else if(extraccion2.equalsIgnoreCase("1")){
            valor2=1;
            }
            else if(extraccion2.equalsIgnoreCase("2")){
            valor2=2;
            }
            else if(extraccion2.equalsIgnoreCase("3")){
            valor2=3;
            }
            else if(extraccion2.equalsIgnoreCase("4")){
            valor2=4;
            }
            else if(extraccion2.equalsIgnoreCase("5")){
            valor2=5;
            }
            else if(extraccion2.equalsIgnoreCase("6")){
            valor2=6;
            }
            else if(extraccion2.equalsIgnoreCase("7")){
            valor2=7;
            }
            else if(extraccion2.equalsIgnoreCase("8")){
            valor2=8;
            }
            else if(extraccion2.equalsIgnoreCase("9")){
            valor2=9;
            }
            else if(extraccion2.equalsIgnoreCase("A")){
            valor2=10;
            }
            else if(extraccion2.equalsIgnoreCase("B")){
            valor2=11;
            }
            else if(extraccion2.equalsIgnoreCase("C")){
            valor2=12;
            }
            else if(extraccion2.equalsIgnoreCase("D")){
            valor2=13;
            }
            else if(extraccion2.equalsIgnoreCase("E")){
            valor2=14;
            }
            else if(extraccion2.equalsIgnoreCase("F")){
            valor2=15;
            }








            String valorFinal=valor1+""+valor2;
            int ValorF=Integer.parseInt(valorFinal);
            resultado1+=((valor1*1)+(valor2*16))+".";
        }
            System.out.println(resultado1);
        } else {
            System.out.println("");
            System.out.print("R: ");
            int R=ENTRADA.nextInt();
            System.out.print("G: ");
            int G=ENTRADA.nextInt();
            System.out.print("B: ");
            int B=ENTRADA.nextInt();
            
            
            Sexa S=new Sexa();
            S.RGBtoSexagesimal(R,G,B);
            S.Operaciones();
            
        }
    }
}

