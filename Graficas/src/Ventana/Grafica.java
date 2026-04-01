//package Ventana;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.border.LineBorder;
public class Grafica extends JFrame implements ActionListener{
    private JPanel panel;
    private JScrollPane DESPLAZAR;
    private JLabel label1,label2;
    private JTextField TEXTO1,TEXTO2;
    private JButton BOTON1;
    private JTextArea AREA;
    int X=0;
    int Y=0;
    int ancho;
    int alto;
    String valores="";
    int escala=10;
    public Grafica(){
    setLayout(null);
    setTitle("Graficas");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    panel=new JPanel();
    panel.setBackground(new Color(255,255,255));
    panel.setBorder(new LineBorder(new Color(0,0,0)));
    panel.setBounds(10,10,400,400);
    add(panel);
    
    AREA=new JTextArea();
    AREA.setBorder(new LineBorder(new Color(0,0,0)));
    AREA.setEditable(false);
    DESPLAZAR=new JScrollPane(AREA);
    DESPLAZAR.setBounds(420,10,100,200);
    add(DESPLAZAR);
    
    label1=new JLabel("X=");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(10,420,200,30);
    add(label1);
    
    TEXTO1=new JTextField();
    TEXTO1.setBounds(40,420,100,30);
    add(TEXTO1);
    
    label2=new JLabel("Y=");
    label2.setFont(new Font("Andale Mono",1,20));
    label2.setBounds(160,420,200,30);
    add(label2);
    
    TEXTO2=new JTextField();
    TEXTO2.setBounds(190,420,100,30);
    add(TEXTO2);
    
    BOTON1=new JButton("Graficar");
    BOTON1.setFont(new Font("Andale Mono",1,20));
    BOTON1.setBounds(310,420,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    
/*    panel.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent E){
     //       1 izquierdo
       //             3 derecho
        if(E.getButton()==1){
        escala=escala+2;
                dibujo d=new dibujo(panel,escala);
                d.dibujos();
                d.DibujarPunto(X, Y);
        }
        if(E.getButton()==3){
        escala=escala-3;
        dibujo d=new dibujo(panel,escala);
        d.dibujos();
        d.DibujarPunto(X, Y);
        }
            
        }
    });
   */ 
    }
    @Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
           X=Integer.parseInt(TEXTO1.getText());
           Y=Integer.parseInt(TEXTO2.getText());
        dibujo d=new dibujo(this.panel,escala);
        d.dibujos();
         d.DibujarPunto(X, Y);
    valores+="X="+X+",   Y="+Y+"\n";
    AREA.setText(valores);
    TEXTO1.setText("");
    TEXTO2.setText("");
    }
    }
  
    public static void main(String args[]){
    Grafica GR=new Grafica();
    GR.setBounds(0,0,600,600);
    GR.setLocationRelativeTo(null);
    GR.setVisible(true);
    }
}
