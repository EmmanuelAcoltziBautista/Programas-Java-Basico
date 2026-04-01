package ventanas;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import java.io.*;
import java.sql.*;
import clases.Conexion;
import javax.swing.*;
public class ListaClientes extends JFrame{
    public void Lista(){
    Document documento=new Document();
    try{
    String ruta=System.getProperty("user.home");
    PdfWriter.getInstance(documento,new FileOutputStream(ruta+"/desktop/ListaClientes.pdf"));
    
    Image header=Image.getInstance("src/images/BannerPDF.jpg");
    
    header.scaleToFit(650,1000);
    header.setAlignment(Chunk.ALIGN_CENTER);
    
    Paragraph parrafo=new Paragraph();
    
    parrafo.setAlignment(Paragraph.ALIGN_CENTER);
    parrafo.add("\n\n Lista de clientes \n\n");
    parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD,BaseColor.BLACK));
    documento.open();
    documento.add(header);
    documento.add(parrafo);
    
    PdfPTable tabla=new PdfPTable(5);
    tabla.addCell("ID");
    tabla.addCell("Nombre");
    tabla.addCell("email");
    tabla.addCell("Telefono");
    tabla.addCell("Direccion");
    
    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst=cn.prepareStatement("select id_cliente,nombre_cliente,mail_cliente,tel_cliente,dir_cliente from clientes");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
        do{
        tabla.addCell(rs.getString(1));
        tabla.addCell(rs.getString(2));
        tabla.addCell(rs.getString(3));
        tabla.addCell(rs.getString(4));
        tabla.addCell(rs.getString(5));
    }while(rs.next());
        documento.add(tabla);
    }
    }catch(Exception E){}
    documento.close();
    JOptionPane.showMessageDialog(null,"EL archivo PDF se creo correctamente");
    
            }catch(Exception E){}
    }
}
