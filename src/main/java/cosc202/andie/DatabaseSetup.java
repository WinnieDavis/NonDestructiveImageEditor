/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Not working yet but will store info like user and their theme preferences/language etc
 * @author winnie
 * info for connecting database --> https://docs.oracle.com/en/java/javase/17/docs/api/java.sql/java/sql/Connection.html
 */
public class DatabaseSetup {
    private static final String URL = "jdbc:sqlite:src/main/java/cosc202/andie/users.db"; // so we know where we're connecting to 
    
    public static void createDatabase() throws SQLException{ ///must use try 
        
        try(Connection c1 = DriverManager.getConnection(URL)){ //DriverManager class helps load connection
            if(c1 != null)
            {
                String sql = "CREATE TABLE IF NOT EXISTS users (" +
                        "name TEXT NOT NULL," +
                        "username TEXT UNIQUE NOT NULL, " +
                        " password TEXT NOT NULL, " +
                        "language TEXT NOT NULL CHECK(language IN('English', 'Chinese', 'Korean' )),"+
                        "theme TEXT)";
                Statement statement1 = c1.createStatement(); //statement for SQL!!
                statement1.execute(sql);
                System.out.println("test table created for SQL");
                
            }
        }catch (Exception e){
            e.printStackTrace();
            
        }
    }
    
    
}
