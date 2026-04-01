package pr;
import java.util.*;
public class NewClass {
public static void main(String args[]){
Scanner ENTRADA=new Scanner(System.in);
    System.out.println("Ingresa la pri");
    String uno=ENTRADA.nextLine();
    System.out.println("Ingresa la se");
String dos=ENTRADA.nextLine();



if(uno.equals(dos)){
    System.out.println("no es");
}else{

int cantidad=uno.length();
String temp="";

for(int i=0;i<=cantidad-1;i++){
String ini=uno.substring(i,i+1);
for(int j=0;j<=cantidad-1;j++){
    String init=dos.substring(j,j+1);
    if(ini.equals(init)){
    temp=temp+init;
    }
    
}
if(temp.equals(uno)){
    System.out.println("true");
}
}




}
}    
}
