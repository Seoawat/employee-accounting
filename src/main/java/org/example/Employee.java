//Employee.java — содержит класс Employee, который представляет одного сотрудника

package org.example;

public class Employee {

    private String fullName;
    private int department;
    private double salary;
    private final int id;

    private static int nextId = 1;

    public Employee(String fullName, int department, double salary) {
        this.fullName = fullName;
        setDepartment(department);
        this.salary = salary;
        this.id = nextId;
        nextId++;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        if (department < 1 || department > 5) {
            throw new IllegalArgumentException("Отдел должен быть от 1 до 5.");
        }
        this.department = department;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Зарплата не может быть отрицательной.");
        }
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", department=" + department +
                ", salary=" + salary +
                '}';
    }
}