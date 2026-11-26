package dao;

import java.sql.*;
import java.io.InputStream;
import java.util.Properties;

public final class DBConnection {
	
    private static final String DEFAULT_URL=
    		"jdbc:mysql://localhost:3306/algo_arena?serverTimezone=UTC";
    
    private DBConnection(){}
    
    public static Connection getConnection() throws SQLException {
    	
        Properties p=new Properties();
        
        try(InputStream in=
        		DBConnection.class.getClassLoader()
        		.getResourceAsStream("database.properties")){
            if(in!=null)p.load(in);
        }
        
        catch(Exception e){
        	throw new SQLException("Cannot read database.properties",e);
        }
        
        
        String url=p.getProperty("db.url",DEFAULT_URL);
        String user=p.getProperty("db.user","root");
        String pass=p.getProperty("db.password","");
        return DriverManager.getConnection(url,user,pass);
    }
}
