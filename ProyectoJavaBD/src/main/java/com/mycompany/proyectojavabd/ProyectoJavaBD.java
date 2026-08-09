/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectojavabd;
import java.sql.*;
 
 
 
public class ProyectoJavaBD {

    public static void main(String[] args) {
      
                try{
    Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/prueba","root","");
    ResultSet r = c.createStatement().executeQuery ("SELECT * FROM personas");
    
    while (r.next()) {
        System.out.println(r.getInt("Id")+ "-" + r.getString("nombre")+ " " + r.getString("apellido")+ "(" + r.getInt("edad")+ " años)");
    }
} catch (SQLException e) {
   System.out.println("Error: " + e.getMessage());
}
    }
}
