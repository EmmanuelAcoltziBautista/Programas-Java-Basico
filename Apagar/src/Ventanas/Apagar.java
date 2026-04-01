package Ventanas;
import java.util.*;
import java.io.*;
public class Apagar {
    public static void main(String args[]){
        try{
        new ProcessBuilder("shutdown -h now").inheritIO().start().waitFor();
        
       
        }catch(Exception E){
            System.out.println(E);
        }
    }
}
