

class Employee {
    int empId;
    String empName;
    double salary;

    // Default constructor
    Employee() {
        empId = 101;
        empName = "Arun";
        salary = 25000;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.display();
    }
}

