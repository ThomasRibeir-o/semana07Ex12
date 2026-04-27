

package com.mycompany.semana07ex12;

import com.mycompany.semana07ex12.classes.Employee;
import com.mycompany.semana07ex12.classes.Firm;
import com.mycompany.semana07ex12.classes.Project;
import java.util.Scanner;


public class Semana07Ex12 {

    public static void fillEmployee(Employee employee) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("fill employee data");
        System.out.println("employee id:");
        employee.setId(scanner.nextInt());
        System.out.println("employee name:");
        employee.setName(scanner.next());
    }
    
    public static void fillProject(Project project) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("fill project data");
        System.out.println("project id:");
        project.setProjectId(scanner.nextInt());
        System.out.println("project name:");
        project.setName(scanner.next());
        System.out.println("projectDescription");
        project.setDescription(scanner.next());
    }
    
    
    public static void main(String[] args) {
        
        Firm firm = new Firm();
        firm.setName("Aracocas");
        
        Employee e1 = new Employee();
        fillEmployee(e1);
        System.out.println(e1.toString());
        
        Employee e2 = new Employee(2, "maria");
        Employee e3 = new Employee(3, "ademar");
        Employee e4 = new Employee(4, "clarisse");
        
        firm.add(e1);
        firm.add(e2);
        firm.add(e3);
        firm.add(e4);
        
        Project p1 = new Project();
        fillProject(p1);
        System.out.println(p1);
        
        Project p2 = new Project();
        p2.setName("apt");
        p2.setProjectId(2);
        p2.setDescription("alguma");
        
        firm.add(p1);
        firm.add(p2);
        
        p1.addEmployee(e1);
        p1.addEmployee(e2);
        p2.addEmployee(e3);
        p2.addEmployee(e4);
        
        System.out.println(firm.listEmployeesAsString());
        System.out.println(firm.listProjectsAsString());
        
    }
}
