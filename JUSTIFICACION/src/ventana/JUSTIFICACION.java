package ventana;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class JUSTIFICACION extends JFrame implements ActionListener {
    private JButton BOTON1,BOTON2,BOTON3;
    private JTextField AREA;
public JUSTIFICACION(){
setLayout(null);
setTitle("Justificacion");
setDefaultCloseOperation(EXIT_ON_CLOSE);

BOTON1=new JButton("Centrado");
BOTON1.setBounds(10,10,100,30);
BOTON1.addActionListener(this);
add(BOTON1);

BOTON2=new JButton("Izquierda");
BOTON2.setBounds(130,10,100,30);
BOTON2.addActionListener(this);
add(BOTON2);

BOTON3=new JButton("Derecha");
BOTON3.setBounds(250,10,100,30);
BOTON3.addActionListener(this);
add(BOTON3);

AREA=new JTextField();
//DESPLAZAR=new JScrollPane(AREA);
AREA.setBounds(10,80,300,300);
add(AREA);

}
public void actionPerformed(ActionEvent A){
if(A.getSource()==BOTON1){
AREA.setHorizontalAlignment(JTextField.CENTER);
}
if(A.getSource()==BOTON2){
    AREA.setHorizontalAlignment(JTextField.LEFT);
}
if(A.getSource()==BOTON3){
AREA.setHorizontalAlignment(JTextField.RIGHT);
}
}
public static void main(String []args) {
        JUSTIFICACION J=new JUSTIFICACION();
        J.setBounds(0,0,500,500);
        J.setVisible(true);
        J.setLocationRelativeTo(null);
    }
    
}
