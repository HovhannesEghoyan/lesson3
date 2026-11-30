package homework.employee;

import homework.exception.CompanyNotFoundException;
import homework.exception.DuplicateEmployeeException;
import homework.exception.EmployeeNotFoundException;
import homework.exception.InvalidSalaryException;


import java.util.Arrays;
import java.util.Scanner;


public class EmployeeDemo {
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeStorage employeeStorage = new EmployeeStorage();
    private static CompanyStorage companyStorage = new CompanyStorage();

    public static void main(String[] args) {
        boolean isRun = true;
        while (isRun) {
            printCommands();
            String s = scanner.nextLine();
            switch (s) {
                case "0":
                    isRun = false;
                    break;
                case "1":
                    addEmployee();
                    break;
                case "2":
                    employeeStorage.print();
                    break;
                case "3":
                    searchEmByID();
                    break;
                case "4":
                    searchByCom();
                    break;
                case "5":
                    searchEmployeeWithMinSalary();
                    break;
                case "6":
                    deleteEmployeeByID();
                    break;
                case "7":
                    addCompany();
                    break;
                case "8":
                    companyStorage.print();
                    break;
                case "9":
                    searchComById();
                    break;
                case "10":
                    printByIdEmpl();
                    break;
                case "11":
                    changeEmployeeCompany();
                    break;
                case "12":
                    printEmployeeCompany();
                    break;
                case "13":
                    changeEmployeeStatus();
                    break;
                case "14":
                    searchEmployeeByStatus();
                    break;
                case "15":
                    searchEmployeeByDepartment();
                    break;
                case "16":
                    changeEmployeeSalary();
                    break;
                case "17":
                    printAllStatuses();
                    break;
                case "18":
                    printAllDepartments();
                    break;
                default:
                    System.out.println("Command not found, please try again");
            }
        }


    }

    private static void printByIdEmpl() {
        System.out.println("Please input ID of company");
        String printByID = scanner.nextLine();
        try {
            if (companyStorage.getById(printByID) != null) {
                employeeStorage.printByIdEmpl(printByID);
            }
        } catch (CompanyNotFoundException e) {
            System.out.println("Error " + e.getMessage());
        }
    }


    private static void addCompany() {
        System.out.println("Please input companyId,name,industry,country");
        String addCom = scanner.nextLine();
        String[] addComsplit = addCom.split(",");
        Company company = new Company(addComsplit[0], addComsplit[1], addComsplit[2], addComsplit[3]);
        companyStorage.addCompany(company);

    }

    private static void searchComById() {
        System.out.println("Please input ID of company");
        String ByIDSearch = scanner.nextLine();
        try {
            Company company = companyStorage.getById(ByIDSearch);
            System.out.println(company);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error " + e.getMessage());
        }

    }

    private static void changeEmployeeCompany() {
        System.out.println("Please input employee ID");
        String employeeId = scanner.nextLine();
        System.out.println("Please input new company ID");
        String newCompanyId = scanner.nextLine();
        try {
            Company newCompany = companyStorage.getById(newCompanyId);
            employeeStorage.changeEmployeeCompany(employeeId, newCompany);



        } catch (CompanyNotFoundException | EmployeeNotFoundException e) {
            System.out.println("Error " + e.getMessage());

        }
    }

    private static void printEmployeeCompany() {
        System.out.println("Please input employee ID");
        String employeeId = scanner.nextLine();
        try {
            employeeStorage.printEmployeeCompany(employeeId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error " + e.getMessage());
        }
    }

    private static void printCommands() {
        System.out.println("Please input 0 for EXIT");
        System.out.println("Please input 1 for ADD EMPLOYEE");
        System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
        System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
        System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println("Please input 5 for SEARCH EMPLOYEES BY MINIMUM SALARY");
        System.out.println("Please input 6 for DELETE EMPLOYEE BY ID");
        System.out.println("Please input 7 for ADD COMPANY");
        System.out.println("Please input 8 for PRINT ALL COMPANIES ");
        System.out.println("Please input 9 for SEARCH COMPANY BY ID");
        System.out.println("Please input 10 for PRINT EMPLOYEE BY COMPANY ID");
        System.out.println("Please input 11 for CHANGE EMPLOYEE COMPANY");
        System.out.println("Please input 12 for PRINT EMPLOYEE COMPANY");
        System.out.println("Please input 13 for CHANGE EMPLOYEE STATUS");
        System.out.println("Please input 14 for SEARCH EMPLOYEES BY STATUS");
        System.out.println("Please input 15 for SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("Please input 16 for CHANGE EMPLOYEE SALARY");
        System.out.println("Please input 17 for PRINT AVAILABLE STATUSES");
        System.out.println("Please input 18 for PRINT AVAILABLE DEPARTMENTS");


    }

    private static void addEmployee() {
        System.out.println("Please input name,surname,employeeID,salary,company,position,status (with ,)");
        String s = scanner.nextLine();
        String[] split = s.split(",");
        Company company;
        try {
            company = companyStorage.getById(split[4]);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error " + e.getMessage());
            return;
        }
        System.out.println("Please input department");
        Department department;
        String depStr = scanner.nextLine();
        try {
            department = Department.valueOf(depStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Please write valid department");
            return;
        }
        EmployeeStatus status = EmployeeStatus.ACTIVE;

        try {
            Employee employee = new Employee(split[0], split[1], split[2], new Scanner(split[3]).nextDouble(), company, split[5], status, department);
            employeeStorage.addEmployee(employee);
        } catch (DuplicateEmployeeException | InvalidSalaryException e) {
            System.out.println("Error " + e.getMessage());
        }


    }

    private static void printAllStatuses() {
        System.out.println("Statusses are");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAllDepartments() {
        System.out.println("Departments are");
        for (Department department : Department.values()) {
            System.out.println(department);

        }
    }

    private static void changeEmployeeStatus() {
        System.out.println("Enter employee ID");
        String ID = scanner.nextLine();
        try {
            Employee employee = employeeStorage.getById(ID);
            System.out.println("Employee status is " + employee.getStatus());
            System.out.println("Enter new status" + Arrays.toString(EmployeeStatus.values()));
            String newSt = scanner.nextLine();
            EmployeeStatus newStatus = EmployeeStatus.valueOf(newSt.toUpperCase());
            employee.setStatus(newStatus);
            System.out.println("Employee status is changes");
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status,please choose valid status");
        }
    }

    private static void searchEmByID() {
        System.out.println("Please input employee ID");
        String searchId = scanner.nextLine();
        try {
            employeeStorage.searchByID(searchId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Exception " + e.getMessage());
        }
    }

    private static void searchByCom() {
        System.out.println("Please input employee company");
        String serachCom = scanner.nextLine();
        employeeStorage.serachByCom(serachCom);
    }

    private static void deleteEmployeeByID() {
        System.out.println("Please input employee ID");
        String delByID = scanner.nextLine();
        employeeStorage.deleteById(delByID);
    }

    private static void searchEmployeeWithMinSalary() {
        System.out.println("Please input minimum salary");
        double minSalary = Double.parseDouble(scanner.nextLine());
        employeeStorage.searchByMinSalary(minSalary);

    }

    private static void searchEmployeeByStatus() {
        System.out.println("Please enter status" + Arrays.toString(EmployeeStatus.values()));
        String bySt = scanner.nextLine();
        try {
            EmployeeStatus status = EmployeeStatus.valueOf(bySt);
            employeeStorage.searchEmployeeByStatus(status);
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong status,please choose valid status");
        }
    }

    private static void searchEmployeeByDepartment() {
        System.out.println("Please enter department " + Arrays.toString(Department.values()));
        String byDep = scanner.nextLine();
        try {
            Department dep = Department.valueOf(byDep.toUpperCase());
            employeeStorage.searchEmployeeByDepartment(dep);
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong department,please choose valid department");
        }
    }

    private static void changeEmployeeSalary() {
        System.out.println("Please input employee's ID");
        String changeEmployeeSalary = scanner.nextLine();
        try {
            Employee employee = employeeStorage.getById(changeEmployeeSalary);
            System.out.println("Employee' salary " + employee.getSalary());
            System.out.println("Please input new salary");
            double newSal = Double.parseDouble(scanner.nextLine());
            employee.setSalary(newSal);
            System.out.println("Employee's salary changed");
        } catch (EmployeeNotFoundException | InvalidSalaryException | NumberFormatException e) {
            System.out.println("Error " + e.getMessage());

        }

    }
}

