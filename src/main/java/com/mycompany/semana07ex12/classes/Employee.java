
package com.mycompany.semana07ex12.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Employee {
    private int id;
    private String name;
        
//- Atributos: nome, identificação (ID), lista de projetos nos quais está envolvido.
//- Métodos: construtores, getters e setters, `toString`, `equals` e `hashCode`, métodos para adicionar e remover projetos.

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public Employee() {
        this.id = -1;
        this.name = "";
    }

    public void copy(Employee outro){
        this.id = outro.getId();
        this.name = outro.getName();
        
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name=" + name + '}';
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + this.id;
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
        final Employee other = (Employee) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    
}
