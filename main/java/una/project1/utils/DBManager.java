package una.project1.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static una.project1.config.AppConfig.*;

public class DBManager {

    public static Connection getConnect(){

        System.out.println("Connecting Database...");
        try{

            String url = "%s://%s/%s".formatted( env("db.prefix"), env("db.host"), env("db.name"));
            Connection conn = DriverManager.getConnection(url,env("db.user"), env("db.password"));

            System.out.println("Connect Database success!");
            return conn;

        }catch (SQLException e){
            System.out.println("[Connect Database Error]: %s".formatted(e.getMessage()));
        }

        return null;
    }

}
