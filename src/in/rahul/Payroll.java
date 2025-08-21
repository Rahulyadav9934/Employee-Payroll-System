package in.rahul;

public class Payroll {
    public static double calculateHRA(double basic) {
        return basic * 0.20;
    }

    public static double calculateDA(double basic) {
        return basic * 0.10;
    }

    public static double calculatePF(double basic) {
        return basic * 0.12;
    }

    public static double calculateTax(double gross) {
        return gross > 50000 ? gross * 0.10 : 0;
    }

    public static double calculateNetSalary(double basic) {
        double hra = calculateHRA(basic);
        double da = calculateDA(basic);
        double pf = calculatePF(basic);
        double gross = basic + hra + da;
        double tax = calculateTax(gross);
        return gross - (pf + tax);
    }
}