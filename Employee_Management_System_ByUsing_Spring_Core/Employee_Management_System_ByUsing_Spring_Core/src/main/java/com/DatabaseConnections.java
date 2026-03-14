package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")
public class DatabaseConnections {

    @Value("${mysqlurl}")
    private String url;

    @Value("${mysqlpassword}")
    private String password;

    @Value("${mysqlusername}")
    private String username;

    @Value("${mysqlDriverClass}")
    private String driverClassName;

    public Connection mysqlDbConnection() {

        Connection con = null;

        try {
            Class.forName(driverClassName);
            con = DriverManager.getConnection(url, username, password);
            System.out.println("MySQL Connection Established");
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        catch (ClassNotFoundException e) {
			// TODO: handle exception
        		e.printStackTrace();
		}

        return con;
    }


    @Override
    public String toString() {
        return "DatabaseConnections [url=" + url + ", password=" + password +
                ", username=" + username + ", driverClassName=" + driverClassName + "]";
    }
}