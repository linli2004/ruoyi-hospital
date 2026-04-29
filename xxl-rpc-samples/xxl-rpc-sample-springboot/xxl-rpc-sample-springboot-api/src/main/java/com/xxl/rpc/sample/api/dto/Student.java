package com.xxl.rpc.sample.api.dto;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 42L;
    private String name;
    private Long id;
    private Integer age;
    private String className;


    public Student() {
    }
    public Student(String name, Long id,Integer age ,String className) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.className = className;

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
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public String getClassName() {
        return className;
    }
    public void setClassName(String className) {
        this.className = className;
    }
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                ", className='" + className + '\'' +
                '}';
    }
}
