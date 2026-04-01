/*
Autor:Emmanuel Acoltzi Bautista
Ubicacion:Mexico.Tlaxcala
Fecha:19/07/2023
correo electronico :basedeemma@gmail.com
correo electronico personal:emmaacoltzibautista@gmail.com
 */
package index;

import Connection.ConnectionDB;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CreateWorkers extends JFrame implements ActionListener {

    private JLabel label1, label2, label3, label4, label5;
    private JTextField TEXT1, TEXT2;
    private JComboBox TEXT3;
    private JButton BUTTON1, BUTTON2;
    String conexion, usuario, contrasena;

    public CreateWorkers() {
        setLayout(null);
        setTitle("Montreal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setIconImage(new ImageIcon(getClass().getResource("../Resources/icon.png")).getImage());

        label1 = new JLabel("New worker");
        label1.setHorizontalAlignment(JLabel.CENTER);
        label1.setForeground(new Color(255, 255, 255));
        label1.setFont(new Font("Andale Mono", 1, 20));
        label1.setBounds(0, 10, 500, 30);
        add(label1);

        label2 = new JLabel("User:");
        label2.setForeground(new Color(255, 255, 255));
        label2.setBounds(10, 80, 200, 30);
        add(label2);

        TEXT1 = new JTextField();
        TEXT1.setFont(new Font("Andale Mono", 1, 20));
        TEXT1.setHorizontalAlignment(JTextField.CENTER);
        TEXT1.setBounds(210, 80, 200, 30);
        add(TEXT1);

        label3 = new JLabel("Password:");
        label3.setForeground(new Color(255, 255, 255));
        label3.setBounds(10, 130, 200, 30);
        add(label3);

        TEXT2 = new JTextField();
        TEXT2.setFont(new Font("Andale Mono", 1, 20));
        TEXT2.setHorizontalAlignment(JTextField.CENTER);
        TEXT2.setBounds(210, 130, 200, 30);
        add(TEXT2);

        label4 = new JLabel("Status:");
        label4.setForeground(new Color(255, 255, 255));
        label4.setBounds(10, 180, 200, 30);
        add(label4);

        TEXT3 = new JComboBox();
        TEXT3.addItem("Admin");
        TEXT3.addItem("Worker");
        TEXT3.setFont(new Font("Andale Mono", 1, 20));
        TEXT3.setBounds(210, 180, 200, 30);
        add(TEXT3);

        BUTTON1 = new JButton("Add");
        BUTTON1.setBackground(new Color(255, 255, 255));
        BUTTON1.setBounds(10, 240, 200, 30);
        BUTTON1.addActionListener(this);
        add(BUTTON1);

        BUTTON2 = new JButton("Go back");
        BUTTON2.setBackground(new Color(255, 255, 255));
        BUTTON2.setBounds(10, 10, 100, 30);
        BUTTON2.addActionListener(this);
        add(BUTTON2);

        /*      label4 = new JLabel("Creado por Emmanuel Acoltzi Bautista ");
        label4.setHorizontalAlignment(JLabel.CENTER);
        label4.setForeground(new Color(255, 255, 255));
        label4.setFont(new Font("Andale Mono", 1, 12));
        label4.setBounds(0, 230, 500, 30);
        add(label4);
         */
        ConnectionDB C = new ConnectionDB();
        conexion = C.Root();
        usuario = C.User();
        contrasena = C.Password();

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
            try {
                String range=(String) TEXT3.getSelectedItem();
                System.out.println(range);
                String query="insert into WORKER values (?,?,?,?)";
                Connection cn = DriverManager.getConnection(conexion, usuario, contrasena);
                PreparedStatement pst = cn.prepareStatement(query);
                pst.setString(1, "0");
                pst.setString(2, TEXT1.getText());
                pst.setString(3, TEXT2.getText());
                pst.setString(4, range);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Creado");

            } catch (Exception E) {
                System.out.println(E);
            }
        }
        if (A.getSource() == BUTTON2) {
            Principal P = new Principal();
            P.setBounds(0, 0, 500, 400);
            P.setLocationRelativeTo(null);
            P.setVisible(true);
            this.setVisible(false);
        }
    }

    public static void main(String args[]) {
        CreateWorkers P = new CreateWorkers();
        P.setBounds(0, 0, 500, 400);
        P.setVisible(true);
        P.setLocationRelativeTo(null);
    }
}
