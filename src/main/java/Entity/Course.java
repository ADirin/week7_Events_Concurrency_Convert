package Entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   //

    private String title;

    @Version
    private int version;

    @ManyToMany
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private Set<Student> students = new HashSet<>();

    public Course() {}
    public Course(String title) {
        this.title = title;
    }

    // helpers
    public void addStudent(Student student) {
        students.add(student);
        student.getCourses().add(this);
    }
}
