package facility;
import java.sql.*;
import java.util.*;
import java.io.*;
import Connection.DataBase;
public class Install {
public static void main(String args[]){
    Scanner OUT=new Scanner(System.in);
    System.out.println("Name");
    String name=OUT.nextLine();
    
    try{
        DataBase da=new DataBase();
        String user=da.user;
        String root=da.root;
        String password=da.password;
        Connection cn=DriverManager.getConnection(root,user,password);
        String query="INSERT INTO ENEMIES VALUES (?,?,?)";
        PreparedStatement pst=cn.prepareStatement(query);
        pst.setString(1, "0");
        pst.setString(2, name);
        pst.setString(3, "FALSE");
        pst.executeUpdate();
    }catch(Exception E){
        System.out.println("Error"+E);
    }finally{
        System.out.println("Finalized");
    }
    
    
    //create file bin
    
    
    String path=System.getProperty("user.home");
    
    FileWriter write;
    PrintWriter lines;
    File FileRead=new File(path+"/Ins.bin");
    try{
   
        FileRead.createNewFile();
        
        write=new FileWriter(FileRead,true);
        lines=new PrintWriter(write);
        lines.print(name);
        lines.close();
        write.close();
        
        
    }catch(Exception E){}
    
    
    
    
}
}
