
package com.mycompany.semana07ex12.classes.manager;

import com.mycompany.semana07ex12.classes.Employee;
import java.util.ArrayList;
import java.util.List;


public class EmployeeManager {
    private List<Employee> employees;
    
    public EmployeeManager() {
        this.employees = new ArrayList<>();
    }

    @Override
    public String toString() {
        String listEmployees = "";
        for(Employee e: employees){
            listEmployees += e.toString() + "\n";
        }    
        return listEmployees;
    }
    
    public void add(Employee employee){
        employees.add(employee);
    }
    
    public boolean remove(Employee employee){
        return employees.remove(employee);
    }
    
    public void remove(int index){
        employees.remove(index);
    }
    
    public boolean removeById(int id){
        for(Employee e: employees){
            if(e.getId() == id){
                employees.remove(e); 
                return true;
            }
        }
        return false;
    }
    
    public Employee search(Employee employee){
        for(Employee e: employees){
            if(e.equals(employee)){
                return e;
            }
        }
        return null;
    }
    
    public Employee search(int id){
        for(Employee e: employees){
            if(e.getId() == id){
                return e; 
            }
        }
        return null;
    }
    
}
