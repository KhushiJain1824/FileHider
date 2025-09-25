package dp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {

    public static Connection connection;

    public static  Connection getConnection(){

       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/File_Hider?useSSL = false" , "root","khushijain182004");
       }
        catch (ClassNotFoundException | SQLException e){
           e.printStackTrace();
        }
        System.out.println("sab tik");
       return connection;

             }
              public static void closeConnection(){

                    if(connection != null){
                        try {
                            connection.close();
                        }catch (SQLException ex){
                            ex.printStackTrace();
                        }
                    }
              }

}

