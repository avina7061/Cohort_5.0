package com.Avina.SpringBootWeb.dto;

import java.time.LocalDate;


public class EmployeeDTO {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate localDate;
    private boolean isActive;

    public EmployeeDTO(Long id, boolean isActive, String name, String email, LocalDate localDate, int age) {
        this.id = id;
        this.isActive = isActive;
        this.name = name;
        this.email = email;
        this.localDate = localDate;
        this.age = age;
    }

    // No-argument constructor (required by ModelMapper)
    public EmployeeDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
