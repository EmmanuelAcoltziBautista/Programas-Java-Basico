package ventanas;
import clases.Conexion;
import javax.swing.*;
import java.sql.*;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import java.io.*;
public class ClientePDF {
    int ID;
    String nombre="";
public void PDF(){
   InformacionCliente In=new InformacionCliente();
    ID=In.ID;

    try{
    Connection cn=Conexion.conectar();
    PreparedStatement pst1=cn.prepareStatement("select nombre_cliente from clientes where id_cliente='"+ID+"'");
    ResultSet rs=pst1.executeQuery();
    if(rs.next()){
    nombre=rs.getString("nombre_cliente");
    }
   cn.close();
    }catch(Exception E){}
   
    
    Document documento=new Document();
    try{
String ruta=System.getProperty("user.home");
PdfWriter.getInstance(documento,new FileOutputStream(ruta+"/desktop/"+nombre+".pdf"));
Image header=Image.getInstance("src/images/BannerPDF.jpg");
header.scaleToFit(650,1000);
header.setAlignment(Chunk.ALIGN_CENTER);

Paragraph parrafo=new Paragraph();

parrafo.setAlignment(Paragraph.ALIGN_CENTER);
   parrafo.add("Informacion del cliente \n\n");
   parrafo.setFont(FontFactory.getFont("Tahoma",20,Font.BOLD,BaseColor.BLACK));
   
   Paragraph parrafo2=new Paragraph();
   parrafo2.setAlignment(Paragraph.ALIGN_CENTER);
   parrafo2.add("\n\n Equipos registrados \n\n");
   parrafo2.setFont(FontFactory.getFont("Tahoma",20,Font.BOLD,BaseColor.BLACK));
   
   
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
   Connection cn1=Conexion.conectar();
   String query="select id_cliente,nombre_cliente,mail_cliente,tel_cliente,dir_cliente from clientes where id_cliente='"+ID+"'";
   PreparedStatement pst=cn1.prepareStatement(query);
   ResultSet rs1=pst.executeQuery();
   if(rs1.next()){
   do{
   tabla.addCell(rs1.getString(1));
   tabla.addCell(rs1.getString(2));
   tabla.addCell(rs1.getString(3));
   tabla.addCell(rs1.getString(4));
   tabla.addCell(rs1.getString(5));
   }while(rs1.next());
   documento.add(tabla);
   }
   }catch(Exception E){}
   documento.add(parrafo2);
  
  PdfPTable tabla2=new PdfPTable(4);
  tabla2.addCell("ID equipo");
  tabla2.addCell("Tipo");
  tabla2.addCell("Marca");
  tabla2.addCell("Estatus");
  try{
  Connection cn3=Conexion.conectar();
  String query2="select id_equipo,tipo_equipo,marca,estatus from equipos where id_cliente='"+ID+"'";
  PreparedStatement pst3=cn3.prepareStatement(query2);
  ResultSet rs=pst3.executeQuery();
  if(rs.next()){
  do{
  tabla2.addCell(rs.getString(1));
  tabla2.addCell(rs.getString(2));
  tabla2.addCell(rs.getString(3));
  tabla2.addCell(rs.getString(4));
  }while(rs.next());
  documento.add(tabla2);
  }
  }catch(Exception E){}
  documento.close();
   JOptionPane.showMessageDialog(null,"El archivo PDF a sido creado");
    }catch(Exception E){}

    
    
}
}