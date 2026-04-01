package ws;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

@WebService(serviceName = "calcula")
public class calcula {

    /**
     * Web service operation
     */
    @WebMethod(operationName = "Calculadora")
    public int Calculadora(@WebParam(name = "dato") int dato, @WebParam(name = "dato2") int dato2, @WebParam(name = "con") int con) {
        //TODO write your implementation code here:
        int resultado=0;
        switch(con){
            case 1:{
            resultado=dato-dato2;
            }break;
            case 2:{
            resultado=dato+dato2;
            }break;
            case 3:{
            resultado=dato*dato2;
            }break;
            default:{
            resultado=0;
            }break;
        }
        return resultado;
    }


}
