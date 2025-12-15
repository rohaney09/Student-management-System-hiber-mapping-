package org.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ProjectId;
    private String projectname;

    @ManyToMany(mappedBy = "projects")
    List<Student> student = new ArrayList<>();

    public void addStudent(Student s) {
        student.add(s);
        s.getProjects().add(this);
    }


    public Project() {}

    public Project(Integer projectId, String projectname, List<Student> student) {
        ProjectId = projectId;
        this.projectname = projectname;
        this.student = student;
    }

    public Integer getProjectId() {
        return ProjectId;
    }

    public void setProjectId(Integer projectId) {
        ProjectId = projectId;
    }

    public String getProjectname() {
        return projectname;
    }

    public void setProjectname(String projectname) {
        this.projectname = projectname;
    }

    public List<Student> getStudent() {
        return student;
    }

    public void setStudent(List<Student> student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Project{" +
                "ProjectId=" + ProjectId +
                ", projectname='" + projectname + '\'' +
                ", student=" + student +
                '}';
    }
}
