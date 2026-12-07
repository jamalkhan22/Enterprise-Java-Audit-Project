package com.jamal.audit;

import jakarta.persistence.*;

@Entity
@Table(name="employees")
@EntityListeners(AuditListener.class)
public class Employee {
    @Id @Column(length=36)
    private String id;
    @Column(nullable=false, length=100)
    private String name;
    @Column(nullable=false, unique=true, length=150)
    private String email;
    @Column(length=80)
    private String department;

    protected Employee() {}
    public Employee(String id, String name, String email, String department) {
        this.id=id; this.name=name; this.email=email; this.department=department;
    }
    public String getId(){return id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getEmail(){return email;}
    public void setEmail(String email){this.email=email;}
    public String getDepartment(){return department;}
    public void setDepartment(String department){this.department=department;}
}
