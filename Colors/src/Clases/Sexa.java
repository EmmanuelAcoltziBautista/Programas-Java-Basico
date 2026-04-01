package Clases;


public class Sexa {
    int RedInt[]=new int[2];
    int GreenInt[]=new int[2];
    int BlueInt[]=new int[2];
    String Red[]=new String[2];
    String Green[]=new String[2];
    String Blue[]=new String[2];

    String contenedor1="";
String contenedor2="";
String contenedor3="";

    String R,G,B;
public void RGBtoSexagesimal(int R,int G,int B){
this.R=""+R;
this.G=""+G;
this.B=""+B;
}    
public void Procesos(){
//rojo
             RedInt[1]=Integer.parseInt(R);
             GreenInt[1]=Integer.parseInt(G);
             BlueInt[1]=Integer.parseInt(B);
            /*int divR=Red/16;
            RedInt[2]=(Red%16);
            RedInt[1]=(divR%16);
            
            //verde
            
            int divG=Green/16;
            GreenInt[2]=(Green%16);
            GreenInt[1]=(divG%16);
            
            
            //azul

            int divB=Blue/16;
            BlueInt[2]=(Blue%16);
            BlueInt[1]=(divB%16);
*/}
public void Operaciones(){
for(int i=1;i<=2;i++){
    for(int i2=0;i2<=255;i2++){
        if(RedInt[i]==i2){
            int rojodivision=i2/16;
            Red[0]=""+(i2%16);
            Red[1]=""+(rojodivision%16);

        }
    }

}

//green


for(int i=1;i<=2;i++){
    for(int i2=0;i2<=255;i2++){
if(GreenInt[i]==i2){
            int verdedivision=i2/16;
            Green[0]=""+(i2%16);
            Green[1]=""+(verdedivision%16);

}
}

}

//blue


for(int i=1;i<=2;i++){
    for(int i2=0;i2<=255;i2++){
if(BlueInt[i]==(i2)){
                int azuldivision=i2/16;
            Blue[0]=""+(i2%16);
            Blue[1]=""+(azuldivision%16);

}
}

}

    
    

}
public void Desifrado(){
for(int i=0;i<=3;i++){
if(Red[i].equals("0")){
contenedor1=contenedor1+"0";
}
if(Red[i].equals("1")){
contenedor1=contenedor1+"1";
}
if(Red[i].equals("2")){
contenedor1=contenedor1+"2";
}
if(Red[i].equals("3")){
contenedor1=contenedor1+"3";
}
if(Red[i].equals("4")){
contenedor1=contenedor1+"4";
}
if(Red[i].equals("5")){
contenedor1=contenedor1+"5";
}
if(Red[i].equals("6")){
contenedor1=contenedor1+"6";
}
if(Red[i].equals("7")){
contenedor1=contenedor1+"7";
}
if(Red[i].equals("8")){
contenedor1=contenedor1+"8";
}
if(Red[i].equals("9")){
contenedor1=contenedor1+"9";
}
if(Red[i].equals("10")){
contenedor1=contenedor1+"A";
}
if(Red[i].equals("11")){
contenedor1=contenedor1+"B";
}
if(Red[i].equals("12")){
contenedor1=contenedor1+"C";
}
if(Red[i].equals("13")){
contenedor1=contenedor1+"D";
}
if(Red[i].equals("14")){
contenedor1=contenedor1+"E";
}if(Red[i].equals("0")){
contenedor1=contenedor1+"0";
}
if(Red[i].equals("1")){
contenedor1=contenedor1+"1";
}
if(Red[i].equals("2")){
contenedor1=contenedor1+"2";
}
if(Red[i].equals("3")){
contenedor1=contenedor1+"3";
}
if(Red[i].equals("4")){
contenedor1=contenedor1+"4";
}
if(Red[i].equals("5")){
contenedor1=contenedor1+"5";
}
if(Red[i].equals("6")){
contenedor1=contenedor1+"6";
}
if(Red[i].equals("7")){
contenedor1=contenedor1+"7";
}
if(Red[i].equals("8")){
contenedor1=contenedor1+"8";
}
if(Red[i].equals("9")){
contenedor1=contenedor1+"9";
}
if(Red[i].equals("10")){
contenedor1=contenedor1+"A";
}
if(Red[i].equals("11")){
contenedor1=contenedor1+"B";
}
if(Red[i].equals("12")){
contenedor1=contenedor1+"C";
}
if(Red[i].equals("13")){
contenedor1=contenedor1+"D";
}
if(Red[i].equals("14")){
contenedor1=contenedor1+"E";
}
if(Green[i].equals("15")){
contenedor1=contenedor1+"F";
}

//blue

if(Blue[i].equals("0")){
contenedor2=contenedor2+"0";
}
if(Blue[i].equals("1")){
contenedor2=contenedor2+"1";
}
if(Red[i].equals("2")){
contenedor1=contenedor1+"2";
}
if(Red[i].equals("3")){
contenedor1=contenedor1+"3";
}
if(Red[i].equals("4")){
contenedor1=contenedor1+"4";
}
if(Red[i].equals("5")){
contenedor1=contenedor1+"5";
}
if(Red[i].equals("6")){
contenedor1=contenedor1+"6";
}
if(Red[i].equals("7")){
contenedor1=contenedor1+"7";
}
if(Red[i].equals("8")){
contenedor1=contenedor1+"8";
}
if(Red[i].equals("9")){
contenedor1=contenedor1+"9";
}
if(Red[i].equals("10")){
contenedor1=contenedor1+"A";
}
if(Red[i].equals("11")){
contenedor1=contenedor1+"B";
}
if(Red[i].equals("12")){
contenedor1=contenedor1+"C";
}
if(Red[i].equals("13")){
contenedor1=contenedor1+"D";
}
if(Red[i].equals("14")){
contenedor1=contenedor1+"E";
}if(Red[i].equals("0")){
contenedor1=contenedor1+"0";
}
if(Red[i].equals("1")){
contenedor1=contenedor1+"1";
}
if(Red[i].equals("2")){
contenedor1=contenedor1+"2";
}
if(Red[i].equals("3")){
contenedor1=contenedor1+"3";
}
if(Red[i].equals("4")){
contenedor1=contenedor1+"4";
}
if(Red[i].equals("5")){
contenedor1=contenedor1+"5";
}
if(Red[i].equals("6")){
contenedor1=contenedor1+"6";
}
if(Red[i].equals("7")){
contenedor1=contenedor1+"7";
}
if(Red[i].equals("8")){
contenedor1=contenedor1+"8";
}
if(Red[i].equals("9")){
contenedor1=contenedor1+"9";
}
if(Red[i].equals("10")){
contenedor1=contenedor1+"A";
}
if(Red[i].equals("11")){
contenedor1=contenedor1+"B";
}
if(Red[i].equals("12")){
contenedor1=contenedor1+"C";
}
if(Red[i].equals("13")){
contenedor1=contenedor1+"D";
}
if(Red[i].equals("14")){
contenedor1=contenedor1+"E";
}
if(Green[i].equals("15")){
contenedor1=contenedor1+"F";
}


}



System.out.println(R+","+G+","+B);
    System.out.println(contenedor1+"-"+contenedor2+"-"+contenedor3);

}

}
