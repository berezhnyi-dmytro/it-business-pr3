package com.example.demo.model;

import jakarta.validation.constraints.*;

public class Student {
    private int id;

    @NotBlank(message = "Ім'я не може бути порожнім")
    private String name;

    @Min(value = 17, message = "Вік повинен бути більшим за 16")
    private int age;

    @NotBlank(message = "Email обов'язковий")
    @Email(message = "Некоректний формат email")
    private String email;

    public Student() {}

    public Student(int id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}