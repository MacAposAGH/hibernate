package pl.edu.agh.mwo.hibernate;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "schoolClasses")
public class SchoolClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private int startYear;

    @Column
    private int currentYear;

    @Column
    private String profile;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="class_id")
    private Set<Student> students = new HashSet<>();

    public SchoolClass() {
    }

    public SchoolClass(String profile, int currentYear, int startYear, Set<Student> students) {
        this.profile = profile;
        this.currentYear = currentYear;
        this.startYear = startYear;
        this.students = students;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getStartYear() {
        return startYear;
    }

    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }

    public int getCurrentYear() {
        return currentYear;
    }

    public void setCurrentYear(int currentYear) {
        this.currentYear = currentYear;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Class: " + profile + " (start year: " + startYear + ", current year: " + currentYear + ")";
    }
}
