import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class ENIGMA extends JFrame implements ActionListener{
	private JScrollPane DESPLAZAR;
	private JTextArea AREA;
	private JTextField TEXTO1;
	private JButton BOTON1,BOTON2,BOTON3;
	String Texto="";

	String AA="1";
	String B="2";
	String C="3";
	String D="4";
	String E="5";
	String F="6";
	String G="7";
	String H="8";
	String I="9";
	String J="10";
	String K="11";
	String L="12";
	String M="13";
	String N="14";
	String O="15";
	String P="16";
	String Q="17";
	String Y="18";
	String X="19";
	String Z="20";


	public ENIGMA(){
	setLayout(null);
	setTitle("ENIGMA");
	setDefaultCloseOperation(EXIT_ON_CLOSE);



	TEXTO1=new JTextField();
	TEXTO1.setBounds(10,10,200,30);
	add(TEXTO1);

	BOTON1=new JButton("Encriptar");
	BOTON1.setBounds(250,10,200,30);
	BOTON1.addActionListener(this);
	add(BOTON1);

	BOTON2=new JButton("Borrar");
	BOTON2.setBounds(250,50,200,30);
	BOTON2.addActionListener(this);
	add(BOTON2);
	
	BOTON3=new JButton("Traducir");
	BOTON3.setBounds(250,90,200,30);
	BOTON3.addActionListener(this);
	add(BOTON3);

	AREA=new JTextArea();
	AREA.setEditable(false);
	JScrollPane DESPLAZAR=new JScrollPane(AREA);
	DESPLAZAR.setBounds(10,200,400,200);
	add(DESPLAZAR);

	}
@Override
public void actionPerformed(ActionEvent A){

	if(A.getSource()==BOTON1){

	String Tex=TEXTO1.getText().trim();
	TEXTO1.setText("");


	if(Tex.equalsIgnoreCase("A")){
	Texto+=AA+"-";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("B")){
	Texto+=B+"-";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("C")){
	Texto+=C+"-";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("D")){
	Texto+=D+"-";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("E")){
	Texto+=E+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("F")){
	Texto+=F+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("G")){
	Texto+=G+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("H")){
	Texto+=H+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("I")){
	Texto+=I+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("J")){
	Texto+=J+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("K")){
	Texto+=K+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("L")){
	Texto+=L+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("M")){
	Texto+=M+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("N")){
	Texto+=N+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("O")){
	Texto+=O+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("P")){
	Texto+=P+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("Q")){
	Texto+=Q+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("Y")){
	Texto+=Y+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("X")){
	Texto+=X+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("Z")){
	Texto+=Z+"-";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	}

	if(A.getSource()==BOTON2){
	AREA.setText("");
	Texto="";
	}
	

	if(A.getSource()==BOTON3){

	String Tex=TEXTO1.getText().trim();
	TEXTO1.setText("");


	if(Tex.equalsIgnoreCase("1")){
	Texto+="A";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("2")){
	Texto+="B";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("3")){
	Texto+="C";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("4")){
	Texto+="D";
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("5")){
	Texto+="E";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("6")){
	Texto+="F";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("7")){
	Texto+="G";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("8")){
	Texto+="H";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("9")){
	Texto+="I";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("10")){
	Texto+="J";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("11")){
	Texto+="K";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("12")){
	Texto+="L";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("13")){
	Texto+="M";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("14")){
	Texto+="N";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("15")){
	Texto+="O";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("16")){
	Texto+="P";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("17")){
	Texto+="Q";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("18")){
	Texto+="Y";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("19")){
	Texto+="X";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	else if(Tex.equalsIgnoreCase("20")){
	Texto+="Z";
	TEXTO1.setText("");
	AREA.setText(Texto);
	}
	}
}
public static void main(String args[]){
	ENIGMA E=new ENIGMA();
	E.setBounds(0,0,500,500);
	E.setLocationRelativeTo(null);
	E.setVisible(true);
	}
}

