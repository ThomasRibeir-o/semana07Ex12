
package com.mycompany.semana07ex12.classes;

import com.mycompany.semana07ex12.classes.manager.EmployeeManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Project {
    private int projectId;
    private String name;
    private String description;
    private EmployeeManager employeesOnProject;

    public Project(int projectId, String name, String description, EmployeeManager employeesOnProject) {
        this.projectId = projectId;
        this.name = name;
        this.description = description;
        this.employeesOnProject = employeesOnProject;
    }

    public Project() {
        this.projectId = -1;
        this.name = "";
        this.description = "";
        this.employeesOnProject = new EmployeeManager();
    }
    
    public void addEmployee(Employee employee){
        this.employeesOnProject.add(employee);
    }
    
    public boolean remove(Employee employee){
        return employeesOnProject.remove(employee);
    }
    
    public void remove(int index){
        employeesOnProject.remove(index);
    }

    
    
    @Override
    public String toString() {
        return "Project{" + "projectId=" + projectId 
                + ", name=" + name + ", description=" + description 
                + "employees on project=" + employeesOnProject + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + this.projectId;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Project other = (Project) obj;
        if (this.projectId != other.projectId) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.description, other.description)) {
            return false;
        }
        return Objects.equals(this.employeesOnProject, other.employeesOnProject);
    }
    
    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EmployeeManager getEmployeesOnProject() {
        return employeesOnProject;
    }

    
    
    
}