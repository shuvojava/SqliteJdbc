import java.sql.*;
public class Sqlitedemo {
    public static void main(String[] args) {
         String droptable = "DROP TABLE IF EXISTS teacher";
         String createtable = " CREATE TABLE IF NOT EXISTS teacher ( id INTEGER PRIMARY KEY AUTOINCREMENT , name text, subject text)";
         String insertdata = "INSERT INTO teacher (name) VALUES ('Sharif'), ( 'Faruk'),( 'Alo')"; 
         String readtable = "SELECT * FROM teacher";
         String updatedata = "UPDATE teacher set name = ? where id = ?";
         String deletedata = "DELETE FROM teacher WHERE id = ?";
         


         try ( Connection conn = DriverManager.getConnection("jdbc:sqlite:shuvo.db")) {

            System.out.println("Connection established");
            System.out.println("Creating table");

             try ( PreparedStatement stmt = conn.prepareStatement(droptable)) {
                stmt.execute();
              }


            try ( PreparedStatement stmt = conn.prepareStatement(createtable)) {
                stmt.execute(); 
            }

            System.out.println("inserting data");

            try ( PreparedStatement stmt = conn.prepareStatement(insertdata)) {
                stmt.executeUpdate(); 
            }

            System.out.println("data after insert ");


            try ( PreparedStatement stmt = conn.prepareStatement(readtable);
                ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Id: " + rs.getInt("id") + ", Name: " + rs.getString("name"));
                     }
               }
               
                 try ( PreparedStatement stmt = conn.prepareStatement(updatedata)) {
                    stmt.setString(1, "Saimon");
                    stmt.setInt(2, 2);
                    stmt.executeUpdate();
                 }

                 System.out.println("data after update ");



                  try ( PreparedStatement stmt = conn.prepareStatement(readtable);
                ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Id: " + rs.getInt("id") + ", Name: " + rs.getString("name"));
                     }
               }

               
                 try ( PreparedStatement stmt = conn.prepareStatement(deletedata)) {
                    stmt.setInt(1, 3);
                    stmt.executeUpdate();
                 }

                 System.out.println("data after delete");

                  try ( PreparedStatement stmt = conn.prepareStatement(readtable);
                ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("id:" + rs.getInt("id") + ", Name:" + rs.getString("name"));
                     }
               }

                 
            } catch (SQLException e) {
               
                System.out.println("erro" + e.getMessage());
            }

         }
    }
