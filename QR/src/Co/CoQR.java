package Co;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.*;
import javax.imageio.ImageIO;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
public class CoQR extends JFrame implements ActionListener{
    private JLabel label1,label2;
    private JButton BOTON1;
    private JTextField TEXTO1;
    FileOutputStream fos;
    ByteArrayOutputStream d;
    public CoQR(){
        setLayout(null);
    setTitle("Codigo QR");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    label1=new JLabel("Escribe para generar un codigo");
    label1.setFont(new Font("Andale Mono",1,20));
    label1.setBounds(100,10,200,30);
    add(label1);
    
    TEXTO1=new JTextField();
    TEXTO1.setFont(new Font("Andale Mono",1,20));
    TEXTO1.setBounds(100,80,200,30);
    add(TEXTO1);
   
    

    
    label2=new JLabel();
    label2.setBounds(10,130,320,320);
    add(label2);
    
    BOTON1=new JButton("Guargar QR");
    BOTON1.setBounds(100,460,200,30);
    BOTON1.addActionListener(this);
    add(BOTON1);
    
    
label1.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent E) {
          String TEXTO=TEXTO1.getText();
         
         d=QRCode.from(TEXTO).withSize(320,320).to(ImageType.PNG).stream();
         try{
         fos=new FileOutputStream(new File("temporal.png"));
         fos.write(d.toByteArray());
         fos.flush();
         fos.close();
         BufferedImage myqr=ImageIO.read(new File("temporal.png"));
         JLabel j=new JLabel(new ImageIcon(myqr));
         Graphics g=label2.getGraphics();
         g.drawImage(myqr,50,-15,j);
         }catch(IOException Es){
         JOptionPane.showMessageDialog(null, Es);
         }
         
         
        }

     
    
});
    }    
@Override
    public void actionPerformed(ActionEvent A){
    if(A.getSource()==BOTON1){
        JFileChooser ch=new JFileChooser();
       int rpt= ch.showSaveDialog(label2);
       if(rpt==JFileChooser.APPROVE_OPTION){
       try{
       String ruta=ch.getSelectedFile().getAbsolutePath()+".png";
       fos=new FileOutputStream(ruta);
       fos.write(d.toByteArray());
       fos.flush();
       fos.close();
       JOptionPane.showMessageDialog(null,"Archivo guardado");
       }catch(Exception E){}
       }
    }
    }
    public static void main(String[] args) {
        CoQR C=new CoQR();
        C.setBounds(0,0,500,600);
        C.setVisible(true);
        C.setLocationRelativeTo(null);
        //C.setResizable(false);
    }
}