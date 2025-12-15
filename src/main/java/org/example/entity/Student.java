package org.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student {
    @Id
    private Integer id;
    private String name;
    private Integer Age;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "adhar_id")
    AdharCard adhar;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "course_id")
    Course course;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "student_project",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    List<Project> projects = new ArrayList<>();



    public void addProject(Project p) {
        projects.add(p);
        p.getStudent().add(this);
    }


    public Student() {
    }

    public Student(Integer id, String name, Integer age, AdharCard adhar, Course course, List<Project> projects) {
        this.id = id;
        this.name = name;
        Age = age;
        this.adhar = adhar;
        this.course = course;
        this.projects = projects;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return Age;
    }

    public void setAge(Integer age) {
        Age = age;
    }

    public AdharCard getAdhar() {
        return adhar;
    }

    public void setAdhar(AdharCard adhar) {
        this.adhar = adhar;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Age=" + Age +
                ", adhar=" + adhar +
                ", course=" + course +
                ", projects=" + projects +
                '}';
    }
}
