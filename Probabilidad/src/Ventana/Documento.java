package Ventana;
import java.io.FileOutputStream;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.sql.*;
import javax.swing.*;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import java.text.SimpleDateFormat;
import java.util.Date;
public class Documento {
    public static String fecha(){
     Date fecha=new Date();
     SimpleDateFormat formato=new SimpleDateFormat("dd/MM/YYYY");
     return formato.format(fecha);
    }
    
    public static String dias(){
    Date di=new Date();
    SimpleDateFormat fodia=new SimpleDateFormat("dd");
    return fodia.format(di);
    }
    public static String Mes(){
    Date me=new Date();
    SimpleDateFormat fome=new SimpleDateFormat("MM");
    return fome.format(me);
    }
    
    public static String Annio(){
    Date Annio=new Date();
    SimpleDateFormat foan=new SimpleDateFormat("YYYY");
    return foan.format(Annio);
    }
    
    public void LISTA(){
   Document documento=new Document();
       try{
           String ruta=System.getProperty("user.home");
           PdfWriter.getInstance(documento,new FileOutputStream(ruta+"/Desktop/TABLA.pdf"));

      
           
           
           Paragraph parrafo=new Paragraph();
   parrafo.setAlignment(Paragraph.ALIGN_CENTER);
   parrafo.setFont(FontFactory.getFont("Tahoma",25,Font.BOLD,BaseColor.RED));
      parrafo.add("");       
   documento.open();
   
   Paragraph p=new Paragraph();
   
           documento.add(parrafo);
           PdfPTable tabla=new PdfPTable(1);
           tabla.addCell("No.");
         
           
           try{
       Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/PROBABILIDAD","root","");
       PreparedStatement pst=cn.prepareStatement("SELECT NUMERO FROM PRO ORDER BY NUMERO ASC");
       ResultSet rs=pst.executeQuery();
       if(rs.next()){
           do{
           
           tabla.addCell(rs.getString(1));
           }while(rs.next());
           
      documento.add(tabla);
       }
       }catch(Exception E) {}
       documento.close();
       JOptionPane.showMessageDialog(null,"El archivo PDF a sido creado");
       }catch(Exception E){}    
}
    
    public void VACIAR(){
    try{
        Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/PROBABILIDAD","root","");
       PreparedStatement pst=cn.prepareStatement("TRUNCATE TABLE PRO");
       pst.executeUpdate();
       JOptionPane.showMessageDialog(null,"Lista vacia");
    }catch(Exception E){}
    }
    
}