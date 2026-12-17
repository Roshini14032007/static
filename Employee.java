class Employee {

    static int nextId = 1001;
    static int count = 0;

    int employeeId;
    String name;
    double salary;

    Employee(String name, double salary) {
        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Ravi", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Kumar", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Arun", 32000);

        System.out.println("Employee Payroll Details");
        System.out.println("------------------------");

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + count);
    }
}
