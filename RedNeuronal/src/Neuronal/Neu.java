package Neuronal;
public class Neu {
public static void main(String args[]){
//variables de entrada
    double X1[]=new double[4];
    double X2[]=new double[4];
    
    
    
    //variables de variacion de pesos
    double wsa[]=new double[4];//neurona intermedia 1
    double wsb[]=new double[4];//neurona intermedia 2
    double us[]=new double[4];//umbral
    
    
    
    //deribada de los pesos
    
    double Dwsa[]=new double[4];
    double Dwsb[]=new double[4];
    double Dus[]=new double[4];//derivada umbral
    
    
    
    
     //postsinaptico
     double h[]=new double[4];
    
    
    double epsilon=0.01;//definimos una constante de aprendizaje

    
    
    
//variables temporales a usar durante las operaciones

double suma1=0;
double suma2=0;
double suma3=0;

//variable de salida de la red

double y=0;
//variable de salida deseada
double t[]=new double[4];

//inicializacion de los pesos

wsa[0]   =   wsb[0]   =   us[0]    =    Dwsa[0] =   Dwsb[0] =   Dus[0]  =   0.34;
wsa[1]   =   wsb[1]   =   us[1]    =    Dwsa[1] =   Dwsb[1] =   Dus[1]  =   0.44;
wsa[2]   =   wsb[2]   =   us[2]    =    Dwsa[2] =   Dwsb[2] =   Dus[2]  =   0.64;
wsa[3]   =   wsb[3]   =   us[3]    =    Dwsa[3] =   Dwsb[3] =   Dus[3]  =   0.74;
        

//Definimos entradas posibles:tabla de verdad
//x1    x2       t
//0      0   ->  1   //resultado deseado
//0      1   ->  2  //resultado deseado
//1      0   ->  3  //resultado deseado
//1      1   ->  4  //resultado deseado

//en este tipo cambiamos los 0 por -1 ya que el cero seria el 1 y para sacar el cero seria -1 :tabla de verdad

//x1    x2        t

//-1      -1   ->  1   //resultado deseado
//-1      1   ->  2  //resultado deseado
//1      -1   ->  3  //resultado deseado
//1      1   ->  4  //resultado deseado


X1[0]=(-1);//0   0
X2[0]=(-1);
X1[1]=(-1);//0  1
X2[1]=(1);
X1[2]=(1);//1   -1
X2[2]=(-1);
X1[3]=(1);//1   1
X2[3]=(2);

//le damos valores deseados a la red

t[0]=1;//el valor 1 representa un primer estado deseado
t[1]=2;//el valor 2 representa un segundo estado deseado
t[2]=3;
t[3]=4;

//imprimir pesos

    System.out.println("PESOS INICIALES \n");
    for(int i=0;i<4;i++){
        System.out.println("w("+(i)+")"+"\t"+wsa[i]);
    }
    System.out.println("\n Umbral inicial\n");
    System.out.println("us"+us[0]+"\n");
    
    //calculos de la red..aprendizaje supervisado
    //iteracciones =1000 para iniciar

       int numeroejemplos=4;
    
    for(int ite=0;ite<1000;ite++){

        for(int j=0;j<numeroejemplos;j++){
                //calculo pstsinaptico...formula: entradas pos su peso menos umbral
                h[j]=((X1[j])+(X2[j]*wsb[j])-(us[j]));
                //salida
                y=h[j];
                //calculamos las variaciones de los pesos w
                //la variacion es: factor de aprendizaje por salida deseada menos real por entrada
                Dwsa[j]=(epsilon*(t[j]-y)*X1[j]);
                Dwsb[j]=(epsilon*(t[j]-y)*X2[j]);
                Dus[j]=(epsilon*(t[j]-y)*(-1));//el -1 es constante
                
                //atualizamos los pesos
                
                suma1=suma1+Dwsa[j];
                suma2=suma2+Dwsb[j];
                suma3=suma3+Dus[j];
               
                //atilizamos los pesos
                
                wsa[j]=suma1+Dwsa[j];
                wsb[j]=suma2+Dwsb[j];
                us[j]=suma3+Dus[j];
                
        
        
        }//for ejemplos
    }//for iteracciones
    
    
    //imprimimos resultados despues de los calculos y las iteracciones
    
    for(int i=0;i<4;i++){
    double salida=(X1[i]*wsa[0]+X2[i]*wsb[0])-us[0];
        System.out.println("salida: X1 \t X2\n["+X1[i]+" \t "+X2[i]+"]");
        System.out.println("salida deseada"+t[i]+"\n");
        System.out.println("Salida Real"+salida);
        salida=0;//inicializamos salida
    }
    
    

}


}