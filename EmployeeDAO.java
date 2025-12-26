package payroll;
import java.sql.*;
public class EmployeeDAO {
    public void addEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO employee VALUES(?,?,?)");
        ps.setInt(1,e.id);
        ps.setString(2,e.name);
        ps.setDouble(3,e.salary);
        ps.executeUpdate();
        con.close();
    }
}
