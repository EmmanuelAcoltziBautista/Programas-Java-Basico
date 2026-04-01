package War;
import java.io.*;
import java.sql.*;
import Connection.DataBase;

public class Start {

    DataBase da = new DataBase();
    String root = da.root;
    String user = da.user;
    String pass = da.password;

    public void Launch() {
        
        File FileRead;
        String temp;
        String content;
        
        String path=System.getProperty("user.home");
        path+="/Ins.bin";
        try{
        FileRead=new File(path);
            BufferedReader bf=new BufferedReader(FileRead);
        }catch(Exception E){}
        
        
        
        try {
            Connection cn = DriverManager.getConnection(root, user, pass);
            PreparedStatement pst = cn.prepareStatement("SELECT * FROM ENEMIES WHERE NAME='' AND LAUNCH='TRUE';");
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                DeleteAll Del = new DeleteAll();
                Del.Delete();

            }
        } catch (Exception E) {
            System.out.println("Error: " + E);
        } finally {
            System.out.println("Correct");
        }

    }

}
