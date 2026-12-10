package OOP;
class EmployeeEg {

    int employeeId;
    String employeeName;
    double basicSalary;

    static String companyName;
    static int employeeCount = 0;

    static {
        companyName = "TCS";
        System.out.println("Company Details Initialized");
    }

    {
        System.out.println("Employee Object Is Being Created");
        employeeCount++;
    }

    EmployeeEg(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }

    void displayEmployeeDetails() {

        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        System.out.println("\n----- Employee Details -----");
        System.out.println("Company Name: " + companyName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Final Salary: " + calculateSalary());
    }

    // Static Method
    static void displayEmployeeCount() {
        System.out.println("\nTotal Employees Created: " + employeeCount);
    }

    public static void main(String[] args) {

        EmployeeEg e1 = new EmployeeEg(101, "Rahul", 30000);
        EmployeeEg e2 = new EmployeeEg(102, "Priya", 40000);
        EmployeeEg e3 = new EmployeeEg(103, "Kiran", 50000);

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();

        displayEmployeeCount();
    }
}
