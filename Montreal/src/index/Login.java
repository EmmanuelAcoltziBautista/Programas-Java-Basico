/*
Created-By; Emmanuel Acoltzi Bautista
email: basedeemma@gmail.com
Date: 16-06-2024
 */
package index;

import Connection.ConnectionDB;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener {

    private JLabel label1, label2, label3, label4, label5;
    private JTextField TEXT1;
    private JPasswordField PASSWORD1;
    private JButton BUTTON1;

    public Login() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setTitle("Montreal");
        setIconImage(new ImageIcon(getClass().getResource("../Resources/icon.png")).getImage());

        label1 = new JLabel("Login");
        label1.setHorizontalAlignment(JLabel.CENTER);
        label1.setFont(new Font("Andale Mono", 1, 30));
        label1.setForeground(new Color(255, 255, 255));
        label1.setBounds(0, 0, 350, 30);
        add(label1);

        label2 = new JLabel("User:");
        label2.setFont(new Font("Andale Mono", 1, 20));
        label2.setHorizontalAlignment(JLabel.CENTER);
        label2.setForeground(new Color(255, 255, 255));
        label2.setBounds(0, 50, 350, 30);
        add(label2);

        TEXT1 = new JTextField();
        TEXT1.setFont(new Font("Andale Mono", 1, 20));
        TEXT1.setHorizontalAlignment(JTextField.CENTER);
        TEXT1.setBounds(80, 80, 200, 30);
        add(TEXT1);

        label3 = new JLabel("Password:");
        label3.setFont(new Font("Andale Mono", 1, 20));
        label3.setHorizontalAlignment(JLabel.CENTER);
        label3.setForeground(new Color(255, 255, 255));
        label3.setBounds(0, 170, 350, 30);
        add(label3);

        PASSWORD1 = new JPasswordField();
        PASSWORD1.setFont(new Font("Andale Mono", 1, 20));
        PASSWORD1.setHorizontalAlignment(JPasswordField.CENTER);
        PASSWORD1.setBounds(80, 220, 200, 30);
        add(PASSWORD1);

        BUTTON1 = new JButton("Ingresar");
        BUTTON1.setBackground(new Color(255, 255, 255));
        BUTTON1.setBounds(80, 270, 200, 30);
        BUTTON1.setFont(new Font("Andale Mono", 1, 20));
        BUTTON1.addActionListener(this);
        add(BUTTON1);

        label4 = new JLabel("");
        label4.setHorizontalAlignment(JLabel.CENTER);
        label4.setForeground(new Color(255, 255, 255));
        label4.setBounds(0, 320, 350, 30);
        add(label4);

        label5 = new JLabel();
        label5.setBounds(0, 0, 500, 500);
        add(label5);

        ImageIcon im = new ImageIcon("src/Resources/fondo.jpg");
        Icon i = new ImageIcon(im.getImage().getScaledInstance(label5.getWidth(), label5.getHeight(), Image.SCALE_DEFAULT));
        label5.setIcon(i);
    }

    @Override
    public void actionPerformed(ActionEvent A) {
        if (A.getSource() == BUTTON1) {
           
            //data of the database
            
            ConnectionDB connection = new ConnectionDB();
            String user = connection.User();
            String pass = connection.Password();
            String root = connection.Root();
            String db=connection.Database();
            

//data of the user

String Worker=TEXT1.getText();
            String Password=PASSWORD1.getText();
    //connection with the database and query               
            try {
                Connection cn1= DriverManager.getConnection(root,user,pass);
                String query="SELECT * FROM WORKER WHERE USER='"+Worker+"' AND PASSWORD='"+Password+"'";
                PreparedStatement pst = cn1.prepareStatement(query);
                ResultSet rs=pst.executeQuery();
                if(rs.next()){
                    String range=rs.getString("STATUS");
                    if(range.equals("Admin")){
                        CreateWorkers Cr=new CreateWorkers();
                        Cr.setBounds(0,0,500,400);
                        Cr.setLocationRelativeTo(null);
                        Cr.setResizable(false);
                        Cr.setVisible(true);
                        this.setVisible(false);
                    }else{
                    Principal P = new Principal();
        P.setBounds(0, 0, 500, 300);
        P.setLocationRelativeTo(null);
        P.setVisible(true);
   
        this.setVisible(false);
                    }

                   // JOptionPane.showMessageDialog(null, "True");
                }else{
                JOptionPane.showMessageDialog(null, "The data is incorrect");
                }
            } catch (Exception E) {
            }
        }
    }

    public static void main(String args[]) {
        Login Lo = new Login();
        Lo.setBounds(0, 0, 350, 400);
        Lo.setResizable(false);
        Lo.setVisible(true);
        Lo.setLocationRelativeTo(null);
    }

}
