package payroll;
public class PayrollService {
    public static double calculateNetSalary(double basic){
        double tax = basic * 0.10;
        double allowance = basic * 0.05;
        return basic + allowance - tax;
    }
}
