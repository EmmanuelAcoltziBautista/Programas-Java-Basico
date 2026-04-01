package sum;
import java.util.*;
public class Suma {
    public static void main(String args[]){
    Scanner OUT=new Scanner(System.in);
    
    String cadena=OUT.nextLine();
    int cantidad=cadena.length();
    int sum=0;
    for(int i=0;i<=cantidad-1;i++){
        int temp=Integer.parseInt(cadena.substring(i,i+1));
        sum+=temp;
    }
        System.out.println(""+sum);
    }
}
