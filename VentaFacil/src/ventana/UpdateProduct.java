/*
Autor:Emmanuel Acoltzi Bautista
Ubicacion:Mexico.Tlaxcala
Fecha:19/07/2023
correo electronico :basedeemma@gmail.com
correo electronico personal:emmaacoltzibautista@gmail.com
 */
package ventana;

import javax.swing.*;
import Connection.ConnectionDB;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class UpdateProduct extends JFrame implements ActionListener {

    private JLabel label1, label2, label3, label4, label5;
    private JComboBox COMBO1;
    private JTextField Text1, Text2;
    private JButton Button1, Button2, Button3, Button4;
    String server = "";
    String user = "";
    String password = "";
    int idProduct;

    public UpdateProduct() {
        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

//setIconImage(new ImageIcon(getClass().getResource("icono.png")).getImage());
        ConnectionDB con = new ConnectionDB();
        server = con.Server;
        user = con.User;
        password = con.Password;

        label1 = new JLabel("Update Product");
        label1.setFont(new Font("Andale Mono", 1, 20));
        label1.setForeground(new Color(255, 255, 255));
        label1.setBounds(100, 10, 300, 30);
        add(label1);

        COMBO1 = new JComboBox();
        try {
            Connection cn = DriverManager.getConnection(server, user, password);
            PreparedStatement pst = cn.prepareStatement("SELECT * FROM Products");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                COMBO1.addItem(rs.getString("Product"));
            }
        } catch (Exception E) {
            System.out.println(E);
        }
        COMBO1.setBounds(10, 80, 200, 30);
        add(COMBO1);

        Button1 = new JButton("Actualizar");
        Button1.setBackground(new Color(255, 255, 255));
        Button1.setBounds(250, 80, 200, 30);
        Button1.addActionListener(this);
        add(Button1);

        label2 = new JLabel("Producto:");
        label2.setFont(new Font("Andale Mono", 1, 12));
        label2.setForeground(new Color(255, 255, 255));
        label2.setBounds(10, 130, 200, 30);
        add(label2);

        Text1 = new JTextField();
        Text1.setBounds(200, 130, 200, 30);
        add(Text1);

        label3 = new JLabel("Precio:");
        label3.setFont(new Font("Ariañ", 1, 12));
        label3.setForeground(new Color(255, 255, 255));
        label3.setBounds(10, 180, 200, 30);
        add(label3);

        Text2 = new JTextField();
        Text2.setBounds(200, 180, 200, 30);
        add(Text2);

        Button2 = new JButton("Actualizar");
        Button2.setBackground(new Color(255, 255, 255));
        Button2.setBounds(10, 230, 200, 30);
        Button2.addActionListener(this);
        add(Button2);

        Button3 = new JButton("Eliminar");
        Button3.setBackground(new Color(255, 255, 255));
        Button3.setBounds(230, 230, 200, 30);
        Button3.addActionListener(this);
        add(Button3);

        Button4 = new JButton("Regresar");
        Button4.setBackground(new Color(255, 255, 255));
        Button4.setBounds(10, 10, 90, 30);
        Button4.addActionListener(this);
        add(Button4);

        label5 = new JLabel();
        label5.setBounds(0, 0, 500, 500);
        add(label5);
        /*
ImageIcon im=new ImageIcon("src/ventana/fondo.jpg");
Icon i=new ImageIcon(im.getImage().getScaledInstance(label5.getWidth(),label5.getHeight(),Image.SCALE_DEFAULT));
label5.setIcon(i);
         */
    }

    @Override
    public void actionPerformed(ActionEvent A) {
        if (A.getSource() == Button1) {
            String busqueda = (String) COMBO1.getSelectedItem();
            try {
                Connection cn1 = DriverManager.getConnection(server, user, password);
                PreparedStatement pst1 = cn1.prepareStatement("select * from productos where producto='" + busqueda + "'");
                ResultSet rs1 = pst1.executeQuery();
                if (rs1.next()) {
                    Text1.setText(rs1.getString("Producto"));
                    Text2.setText(rs1.getString("precio"));
                    idProduct = Integer.parseInt(rs1.getString("id"));
                }
            } catch (Exception E) {
            }
        }
        if (A.getSource() == Button4) {
            index P = new index();
            P.setBounds(0, 0, 500, 400);
            P.setLocationRelativeTo(null);
            P.setVisible(true);
            this.setVisible(false);
        }
        if (A.getSource() == Button2) {
            //actualizo
            try {
                Connection cn2 = DriverManager.getConnection(server, user, password);
                PreparedStatement pst2 = cn2.prepareStatement("update productos set producto=?, precio=? where id='" + idProduct + "'");
                pst2.setString(1, Text1.getText().trim());
                pst2.setString(2, Text2.getText().trim());
                pst2.executeUpdate();
                JOptionPane.showMessageDialog(null, "La actualizacion se realizo con exito");
            } catch (Exception E) {
            }
        }
        if (A.getSource() == Button3) {
            try {
                Connection cn3 = DriverManager.getConnection(server, user, password);
                PreparedStatement pst3 = cn3.prepareStatement("delete from productos where id='" + idProduct + "'");
                pst3.executeUpdate();
                JOptionPane.showMessageDialog(null, "El producto se elimino con exito");
            } catch (Exception E) {
            }
        }

    }

    public static void main(String args[]) {
        UpdateProduct AP = new UpdateProduct();
        AP.setBounds(0, 0, 500, 500);
        AP.setVisible(true);
        AP.setLocationRelativeTo(null);
        AP.setResizable(true);
    }
}
