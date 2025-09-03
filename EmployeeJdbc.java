import java.sql.*;

public class EmployeeJdbc {
    public static void main(String[] args) {
        String sql = "select * from employees"; // make sure table name matches
        String url = "jdbc:mysql://localhost:3306/companyDB";
        String user = "root";
        String password = "root";

        // try-with-resources automatically closes Connection, Statement, and ResultSet
        try (Connection c = DriverManager.getConnection(url, user, password);
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("emp_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String dept = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.println(id + " | " + firstName + " | " + lastName + " | " + dept + " | " + salary);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
