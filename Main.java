package payroll;
public class Main {
    public static void main(String[] args) throws Exception {
        Employee e = new Employee(1,"John",30000);
        EmployeeDAO dao = new EmployeeDAO();
        dao.addEmployee(e);
        double net = PayrollService.calculateNetSalary(e.salary);
        System.out.println("Net Salary: "+net);
    }
}
