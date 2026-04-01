package ventanas;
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

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import java.io.FileOutputStream;
public class RegistroAlumnos extends JFrame implements ActionListener{
	private JLabel label1,label2,label3,label4;
	private JTextField TEXTO1,TEXTO2,TEXTO3;
	private JButton BOTON1,BOTON2,BOTON3,BOTON4,BOTON5;
	public RegistroAlumnos(){
	setLayout(null);
	setTitle("Registro alumnos");
	setDefaultCloseOperation(EXIT_ON_CLOSE);

	label1=new JLabel("Nombre");
	label1.setBounds(10,0,100,60);
	add(label1);

	TEXTO1=new JTextField();
	TEXTO1.setBounds(10,80,200,30);
	add(TEXTO1);

	label2=new JLabel("Grupo");
	label2.setBounds(10,120,200,60);
	add(label2);

	TEXTO2=new JTextField();
	TEXTO2.setBounds(10,190,200,30);
	add(TEXTO2);

	BOTON1=new JButton("Registrar");
	BOTON1.setBounds(10,230,100,60);
	BOTON1.addActionListener(this);
	add(BOTON1);

	BOTON2=new JButton("Modificar");
	BOTON2.setBounds(130,230,100,60);
	BOTON2.addActionListener(this);
	add(BOTON2);

	BOTON3=new JButton("Eliminar");
	BOTON3.setBounds(250,230,100,60);
	BOTON3.addActionListener(this);
	add(BOTON3);

        BOTON5=new JButton("Generar PDF");
        BOTON5.setBounds(370,230,120,60);
        BOTON5.addActionListener(this);
        add(BOTON5);
        
	label3=new JLabel("Ingresa el codigo del alumno");
	label3.setBounds(10,300,300,60);
	add(label3);

	TEXTO3=new JTextField();
	TEXTO3.setBounds(180,320,200,30);
	add(TEXTO3);

	BOTON4=new JButton("Buscar");
	BOTON4.setBounds(10,360,100,60);
	BOTON4.addActionListener(this);
	add(BOTON4);

	label4=new JLabel("");
label4.setBounds(10,420,500,60);
	add(label4);

	}
	@Override
public void actionPerformed(ActionEvent A){

    //REGISTRAR
    
    try{
	if(A.getSource()==BOTON1){
//comilla 1 ruta nombre de la base
//comilla 2 nombre de la base
//comilla 3 contraseña de la base
	Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
//query es la instruccion
	PreparedStatement pst=cn.prepareStatement("insert into alumnos values (?, ?, ?)");
	pst.setString(1, "0");
	pst.setString(2, TEXTO1.getText().trim());
	pst.setString(3, TEXTO2.getText().trim());
	pst.executeUpdate();

	TEXTO1.setText("");
	TEXTO2.setText("");
	label4.setText("Registro exitoso");
	}
	}catch(Exception E){
            JOptionPane.showMessageDialog(null,"Error en la insercion"+E);
	}
    
    //MODIFICAR

    try{
        if(A.getSource()==BOTON2){
            String ID = TEXTO3.getText().trim();
    Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion","root","");
    PreparedStatement pst=cn.prepareStatement("update alumnos set NombreAlumno = ?, Grupo = ? where ID = "+ID);
    pst.setString(1, TEXTO1.getText().trim());
    pst.setString(2, TEXTO2.getText().trim());
    pst.executeUpdate();
    
    label4.setText("Modificacion exitosa");
        }
    }catch(Exception E){
    }

    
    
//ELIMINAR
    
    try{
        if(A.getSource()==BOTON3){
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion","root","");
       PreparedStatement pst = cn.prepareStatement("delete from alumnos where ID = ?");
       
       pst.setString(1, TEXTO3.getText().trim());
      pst.executeUpdate();
      
      TEXTO1.setText("");
       TEXTO2.setText("");
       TEXTO3.setText("");
       label4.setText("Eliminacion exitosa");
       
        }
    }catch(Exception E){
    }
    
    //BUSCAR
    
	try{
	if(A.getSource()==BOTON4){
	Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion","root","");
	PreparedStatement pst=cn.prepareStatement("select * from alumnos where ID = ?");
	
	pst.setString(1, TEXTO3.getText().trim());
	
//nos permite saber si se sencontro o no

	ResultSet rs=pst.executeQuery();

	if(rs.next()){
	TEXTO1.setText(rs.getString("NombreAlumno"));
	TEXTO2.setText(rs.getString("Grupo"));
	}else{
	JOptionPane.showMessageDialog(null,"Alumno no registrado");
      
	}
	
	}
	}catch(Exception E){
            JOptionPane.showMessageDialog(null,"Error en la obtencion"+E);
        }
        
        //boton5 pdf
        
       
        if(A.getSource()==BOTON5){
            Document documento=new Document();
            try{      
       String ruta=System.getProperty("user.home");
       PdfWriter.getInstance(documento, new FileOutputStream(ruta+"/desktop/Reporte.pdf"));
       
       //aqui el brindamos la ubicacion a la imagen
       
       Image header=Image.getInstance("src/img/header.png");

       header.scaleToFit(650,1000);

       header.setAlignment(Chunk.ALIGN_CENTER);
       
       Paragraph parrafo=new Paragraph();

       parrafo.setAlignment(Paragraph.ALIGN_CENTER);

       parrafo.add("Formato creado por Emmanuel Acoltzi Bautista ©\n\n");

       parrafo.setFont(FontFactory.getFont("Tahoma",18,Font.BOLD,BaseColor.DARK_GRAY));

       parrafo.add("Alumnos Registrados \n\n");
       
       documento.open();

       documento.add(header);

       documento.add(parrafo);
       
       PdfPTable tabla=new PdfPTable(3);
       tabla.addCell("Codigo");
       tabla.addCell("Nombre del alumno");
tabla.addCell("Grupo");
       
       try{
Connection cn=DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion","root","");
PreparedStatement pst=cn.prepareStatement("select * from alumnos");

ResultSet rs=pst.executeQuery();
if(rs.next()){
do{
tabla.addCell(rs.getString(1));
tabla.addCell(rs.getString(2));
tabla.addCell(rs.getString(3));
}while(rs.next());
documento.add(tabla);
}
       }catch(Exception E){}
           documento.close();
JOptionPane.showMessageDialog(null,"El archivo PDF a sido creado");
            }catch(Exception E){
            }
            }
}
public static void main(String args[]){
	RegistroAlumnos R=new RegistroAlumnos();
	R.setBounds(0,0,550,550);
	R.setVisible(true);
	R.setLocationRelativeTo(null);
	}
}