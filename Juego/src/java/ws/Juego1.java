package ws;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import java.util.*;
@WebService(serviceName = "Juego1")
public class Juego1 {

    /**
     * Web service operation
     */
    @WebMethod(operationName = "salida")
    public String salida(@WebParam(name = "entrada") int entrada) {
        //TODO write your implementation code here:
          float NUMERO;
    NUMERO=(float)Math.random();
  //      System.out.println(NUMERO);
    
        String salida="";
        System.out.println("1=tijera 2=papel 3=piedra");
        int n=entrada;
        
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
        resultado="ganaste";
        }
        
  
        return resultado;
    }

}
