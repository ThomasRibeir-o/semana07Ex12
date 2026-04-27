/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana07ex12.classes.manager;

import com.mycompany.semana07ex12.classes.Project;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thommy
 */
public class ProjectManager {
    private List<Project> projects;

    public ProjectManager(){
        this.projects = new ArrayList();
    }
    
    public void add(Project project){
        projects.add(project);
    }

    @Override
    public String toString() {
        String listProjects = "";
        for(Project p: projects){
            listProjects += p.toString() + "\n";
        }    
        return listProjects;
    }
    
    
    
    public boolean remove(Project project){
        return projects.remove(project);
    }
    
    public void remove(int index){
        projects.remove(index);
    }
    
    public boolean removeById(int id){
        for(Project p: projects){
            if(p.getProjectId() == id){
                projects.remove(p);
                return true;
            }
        }
        return false;
    }
    
    public Project search(Project project){
        for(Project e: projects){
            if(e.equals(project)){
                return e;
            }
        }
        return null;
    }
    
    public Project search(int ProjectId){
        for(Project e: projects){
            if(e.getProjectId() == ProjectId){
                return e; 
            }
        }
        return null;
    }
    
    
    
}
