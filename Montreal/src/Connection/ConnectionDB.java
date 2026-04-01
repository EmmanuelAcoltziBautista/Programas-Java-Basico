/*
Autor:Emmanuel Acoltzi Bautista
Ubicacion:Mexico.Tlaxcala
Fecha:19/07/2023
correo electronico :basedeemma@gmail.com
correo electronico personal:emmaacoltzibautista@gmail.com
 */
package Connection;

public class ConnectionDB {

    public String Root() {
        String root = "jdbc:mysql://localhost/MONTREAL";
        return root;
    }

    public String User() {
        String user = "Emmanuel";
        return user;
    }

    public String Password() {
        String pass = "123";
        return pass;
    }
    public String Database(){
        String name="MONTREAL";
        return name;
    }
}
