import java.sql.*;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ROLL NO whose data id to be Updated: ");
        int ROLL = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New NAME: ");
        String NAME = sc.nextLine();

        System.out.print("Enter New MARKS: ");
        int MARKS = sc.nextInt();

        sc.close();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE",
                    "system",
                    "Ir0nm@n8"
            );

            PreparedStatement stmt =
                    con.prepareStatement("UPDATE students SET NAME=?, MARKS=? WHERE ROLL=?");

            stmt.setString(1, NAME);
            stmt.setInt(2, MARKS);
            stmt.setInt(3, ROLL);

            int count = stmt.executeUpdate();
            System.out.println(count + " row(s) updated successfully");

            con.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}