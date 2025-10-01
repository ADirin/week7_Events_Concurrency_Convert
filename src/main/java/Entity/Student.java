package Entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Boolean → "Y"/"N" in DB using converter
    private Boolean active;
    @Version
    private int version;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Concurrency control


    // Relationships
    @ManyToMany(mappedBy = "students", cascade = CascadeType.ALL)
    private Set<Course> courses = new HashSet<>();

    public Student() {}
    public Student(String name, Boolean active) {
        this.name = name;
        this.active = active;
    }

    // === Lifecycle Hooks ===
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        System.out.println("PrePersist: Student created at " + createdAt);
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        System.out.println("PreUpdate: Student updated at " + updatedAt);
    }

    @PostPersist
    protected void afterCreate() {
        System.out.println("PostPersist: Student persisted with ID " + id);
    }

    public Long getId() {
        return id;
    }

    public void setName(String aliceWonderland) {
        name = aliceWonderland;
    }

    public Collection<Course> getCourses() {
        return courses;
    }

    // getters & setters omitted for brevity
}
