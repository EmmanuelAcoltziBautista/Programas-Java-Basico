/*
Creado por Emmanuel Acoltzi Bautista

*/
package ventana;
import java.sql.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Agregar extends JFrame implements ActionListener{
private JButton BOTON1,BOTON2;
int cantidad,i;
private JScrollPane DESPLAZAR;
private JTextArea AREA;
String Inicio="";
        String Desarrollo="";
String Descenlace="];\n" +
"\n" +
"</script>\n" +
"\";\n" +
"\n" +
"?>\n" +
"<html>\n" +
"<head>\n" +
"\n" +
"<meta Charset=\"UTF-8\">\n" +
"<title>EVA</title>\n" +
"<link rel=\"stylesheet\" type=\"text/css\" href=\"styles/estilos.css\">\n" +
"<script src=\"brain.js\"></script>\n" +
"\n" +
"<script>\n" +
"\n" +
"const red = new brain.recurrent.LSTM();\n" +
"\n" +
"\n" +
"// Entrenar la red neuronal\n" +
"red.train(Datos, {\n" +
"  iterations: 200,\n" +
"  log: true\n" +
"});\n" +
"\n" +
"</script>\n" +
"\n" +
"</head>\n" +
"<body>\n" +
"<a href=\"admins/index.php\" class=\"Submit\">Solo para Desarrolladores</a>\n" +
"<center>\n" +
"<h1>EVA</h1>\n" +
"</center>\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"<center>\n" +
"<form method=\"post\">\n" +
"<input type=\"text\" id=\"BUS\" name=\"BUS\" placeholder=\"Escribe aqui...\" class=\"texto\">\n" +
"<input type=\"submit\" id=\"Send\" name=\"Send\" value=\"Enviar\" class=\"Submit\">\n" +
"</form>\n" +
"<br/>\n" +
"\n" +
"\n" +
"<?php\n" +
"\n" +
"\n" +
"//SI TOCA EL BOTON\n" +
"\n" +
"if(ISSET($_POST[\"Send\"])){\n" +
"\n" +
"$ENTRADA=$_POST[\"BUS\"];\n" +
"\n" +
"\n" +
"\n" +
"echo \"\n" +
"<script>\n" +
"\n" +
"\n" +
"// Función para obtener la respuesta del chatbot\n" +
"function ObtenerMensajeChatBot(Mensaje) {\n" +
"  const salida = red.run(Mensaje);\n" +
"  return salida;\n" +
"}\n" +
"\n" +
"// Ejemplo de uso\n" +
"const entrada = '$ENTRADA';\n" +
"const MensajeFinal = ObtenerMensajeChatBot(entrada);\n" +
"alert(MensajeFinal);\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"\n" +
"</script>\";\n" +
"\n" +
"\n" +
"}\n" +
"?>\n" +
"\n" +
"\n" +
"\n" +
"<footer>\n" +
"Creado por Emmanuel Acoltzi Bautista ©\n" +
"</footer>\n" +
"</body>\n" +
"</html>";
    public Agregar(){
    setLayout(null);
    setTitle("Agregar");
setDefaultCloseOperation(EXIT_ON_CLOSE);
    
setIconImage(new ImageIcon(getClass().getResource("2.png")).getImage());
        
BOTON1=new JButton("Generar");
        BOTON1.setBounds(10,10,200,30);
        BOTON1.addActionListener(this);
        add(BOTON1);
    
        BOTON2=new JButton("Guardar");
        BOTON2.setBounds(220,10,200,30);
        BOTON2.addActionListener(this);
        add(BOTON2);
   
        AREA=new JTextArea();
        DESPLAZAR=new JScrollPane(AREA);
        DESPLAZAR.setBounds(10,80,400,400);
        add(DESPLAZAR);
    
    }
    @Override
    public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
    Conexion conex=new Conexion();
    String conexio=conex.rut;
    String usu=conex.user;
    String contra=conex.password;
    try{
    Connection cn=DriverManager.getConnection(conexio,usu,contra);
    PreparedStatement pst=cn.prepareStatement("select count(PCLAVE) as cantidad from datos");
    ResultSet rs=pst.executeQuery();
    if(rs.next()){
    //JOptionPane.showMessageDialog(null,rs.getString(1));
    cantidad=Integer.parseInt(rs.getString(1));
    }
    }catch(Exception E){
    System.out.print(E);
    }
   for(i=0;i<=cantidad-2;i++){
       Desarrollo+="{ input: '$arreglo1["+i+"]', output: '$arreglo2["+i+"]' },\n";
   }
Desarrollo+="{ input: '$arreglo1["+i+"]', output: '$arreglo2["+i+"]' }\n";
      
// System.out.println(Desarrollo);
AREA.setText(Inicio+Desarrollo+Descenlace);
}


if(A.getSource()==BOTON2){
String todo=AREA.getText();
    System.out.println(todo);
File Archivo;
FileWriter escribir;
PrintWriter linea;
Archivo=new File("C:/xampp/htdocs/eva/index.php");
try{
Archivo.createNewFile();
escribir=new FileWriter(Archivo,true);
linea=new PrintWriter(escribir);
linea.print(todo);
linea.close();
escribir.close();
JOptionPane.showMessageDialog(null,"Archivo creado con exito");
}catch(Exception E){
    System.out.println(E);
}
}
    }
public static void main(String args[]){
    Agregar Ag=new Agregar();
    Ag.setBounds(0,0,500,600);
    Ag.setLocationRelativeTo(null);
    Ag.setResizable(true);
    Ag.setVisible(true);
}
}
