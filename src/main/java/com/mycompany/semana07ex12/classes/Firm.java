
package com.mycompany.semana07ex12.classes;

import com.mycompany.semana07ex12.classes.manager.EmployeeManager;
import com.mycompany.semana07ex12.classes.manager.ProjectManager;
import java.util.ArrayList;


public class Firm {
    private String name;
    private ProjectManager projects;
    private EmployeeManager contractEmployees;
    
/*
- Atributos: nome da empresa, lista de projetos disponíveis, lista de funcionários contratados.
- Métodos: adicionar e remover projetos[X], adicionar e remover funcionários[X], listar todos os projetos e funcionários[X], identificar o funcionário mais e menos produtivo.
*/            

    public Firm(String name, ProjectManager projects, EmployeeManager contractEmployees) {
        this.name = name;
        this.projects = projects;
        this.contractEmployees = contractEmployees;
    }
    
    public Firm() {
        this.name = "";
        this.projects = new ProjectManager();
        this.contractEmployees = new EmployeeManager();
    }
    
    public String listProjectsAsString(){
        return projects.toString();
    }
    
    public String listEmployeesAsString(){
        return contractEmployees.toString();
    }
    
    public void add(Project project){
        projects.add(project);
    }
    
    public boolean remove(Project project){
        return projects.remove(project);
    }
    
    public void removeProjectByIndex(int index){
        projects.remove(index);
    }
    
    public boolean removeProjectById(int id){
        return projects.removeById(id);
    }

    public void add(Employee employee){
        contractEmployees.add(employee);
    }
    
    public boolean remove(Employee employee){
        return contractEmployees.remove(employee);
    }
    
    public void removeEmployeeByIndex(int index){
        contractEmployees.remove(index);
    }
    
    public boolean removeEmployeeById(int id){
        return contractEmployees.removeById(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
            
}
