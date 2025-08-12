//EmployeeBook.java — содержит логику работы с массивом сотрудников

package org.example;

import org.example.Employee; // Импорт класса Employee

public class EmployeeBook {

    private static final int EMPLOYEE_COUNT = 10;
    private static Employee[] employees = new Employee[EMPLOYEE_COUNT];

    public static void main(String[] args) {
        // Заполнение тестовыми данными
        employees[0] = new Employee("Иван Иванов", 1, 80000);
        employees[1] = new Employee("Петр Петров", 2, 90000);
        employees[2] = new Employee("Сидор Сидоров", 1, 75000);
        employees[3] = new Employee("Анна Смирнова", 3, 95000);
        employees[4] = new Employee("Елена Кузнецова", 2, 82000);
        employees[5] = new Employee("Михаил Михайлов", 4, 100000);
        employees[6] = new Employee("Ольга Орлова", 5, 70000);
        employees[7] = new Employee("Дмитрий Федоров", 3, 88000);
        employees[8] = new Employee("Наталья Волкова", 4, 92000);
        employees[9] = new Employee("Алексей Лебедев", 5, 65000);

        // Вывод всей информации
        printAllEmployees();
        System.out.println();

        System.out.println("Сумма затрат на зарплаты: " + getTotalSalary() + " руб.");
        System.out.println();

        System.out.println("Сотрудник с минимальной зарплатой:");
        System.out.println(findEmployeeWithMinSalary());
        System.out.println();

        System.out.println("Сотрудник с максимальной зарплатой:");
        System.out.println(findEmployeeWithMaxSalary());
        System.out.println();

        System.out.println("Средняя зарплата: " + String.format("%.2f", getAverageSalary()) + " руб.");
        System.out.println();

        System.out.println("ФИО всех сотрудников:");
        printAllFullNames();
    }

    public static void printAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public static double getTotalSalary() {
        double total = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                total += employee.getSalary();
            }
        }
        return total;
    }

    public static Employee findEmployeeWithMinSalary() {
        Employee minEmployee = null;
        for (Employee employee : employees) {
            if (employee != null && (minEmployee == null || employee.getSalary() < minEmployee.getSalary())) {
                minEmployee = employee;
            }
        }
        return minEmployee;
    }

    public static Employee findEmployeeWithMaxSalary() {
        Employee maxEmployee = null;
        for (Employee employee : employees) {
            if (employee != null && (maxEmployee == null || employee.getSalary() > maxEmployee.getSalary())) {
                maxEmployee = employee;
            }
        }
        return maxEmployee;
    }

    public static double getAverageSalary() {
        double total = getTotalSalary();
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                count++;
            }
        }
        return count > 0 ? total / count : 0;
    }

    public static void printAllFullNames() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.getFullName());
            }
        }
    }
}