package org.example.entity;

import jakarta.persistence.*;

@Entity
public class AdharCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Adharid;
    private Integer Adharno;
    private Integer Dob;

    @OneToOne(mappedBy = "adhar", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    Student student;

    public AdharCard() {}

    public AdharCard(Integer adharid, Integer adharno, Integer dob, Student student) {
        Adharid = adharid;
        Adharno = adharno;
        Dob = dob;
        this.student = student;
    }

    public Integer getAdharid() {
        return Adharid;
    }

    public void setAdharid(Integer adharid) {
        Adharid = adharid;
    }

    public Integer getAdharno() {
        return Adharno;
    }

    public void setAdharno(Integer adharno) {
        Adharno = adharno;
    }

    public Integer getDob() {
        return Dob;
    }

    public void setDob(Integer dob) {
        Dob = dob;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "AdharCard{" +
                "Adharid=" + Adharid +
                ", Adharno=" + Adharno +
                ", Dob=" + Dob +
                ", student=" + student +
                '}';
    }
}
