import java.sql.Connection;
import java.sql.DriverManager;


    public class Jdbc_connection {
        public static void main(String[] args) {
            try {
                // 1. Register Driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                //2. Create Connection
                String mysqlUrl = "jdbc:mysql://localhost:3306/advjava";
                String userName = "root";
                String password = "root";
                Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
                //3. Successes message
                System.out.println("CONNECTION SUCCESSFUL...");

                //4. connection close
                con.close();

            } //exception handle
            catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }



