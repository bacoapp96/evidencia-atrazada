/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.bacoapp.crudbacoapp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class CrudbacoappJdbc {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bacoapp";
        String user ="root";
        String password = "";
        
        try {
            
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            
            /*INSERTAR */
            stmt.execute("INSERT INTO CLIENTE( Nombre, Telefono, Direccion) VALUES ( 'jose', '32112', 'AVE')");
           
            
            /*LISTAR
            ResultSet rs = stmt.executeQuery("SELECT * FROM CLIENTE");
            while (rs.next()){
                System.out.println("Id_cliente: " + rs.getInt("Id_cliente"));
                System.out.println("Nombre: " + rs.getString("Nombre"));
                System.out.println("Telefono: " + rs.getString("Telefono"));
                System.out.println("Direccion: " + rs.getString("Direccion"));
            }*/
            
            
            /*MODIFICAR
             stmt.execute("UPDATE Cliente SET Telefono = 4567 WHERE Id_cliente =7");
            */
            
             /*ELIMINAR
            stmt.execute("DELETE FROM Cliente  Id_cliente =7 ");
            */
            
            
            
            System.out.println("Cliente creado");
            
            
        } catch (Exception e) {
            System.out.print("Tenes un error" + e);
           
        }
              
       
    }
}
