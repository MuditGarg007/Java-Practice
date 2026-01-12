interface PayableQ17 {
    double calculatePay();
}

class HourlyEmployee implements PayableQ17 {
    double hourlyRate;
    int hoursWorked;

    public HourlyEmployee(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class SalariedEmployeeQ17 implements PayableQ17 {
    double weeklySalary;

    public SalariedEmployeeQ17(double weeklySalary) {
        this.weeklySalary = weeklySalary;
    }

    @Override
    public double calculatePay() {
        return weeklySalary;
    }
}

public class Question17 {
    public static void main(String[] args) {
        PayableQ17 e1 = new HourlyEmployee(20.0, 40);
        System.out.println("Hourly Employee Pay (40 hrs @ $20/hr): $" + e1.calculatePay());

        PayableQ17 e2 = new SalariedEmployeeQ17(1000.0);
        System.out.println("Salaried Employee Pay (Weekly): $" + e2.calculatePay());
    }
}