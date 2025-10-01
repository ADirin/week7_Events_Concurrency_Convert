import Entity.Course;
import Entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("studentPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

// Create students
        Student s1 = new Student("Alice", true);
        Student s2 = new Student("Timo", false);
        em.persist(s1);
        em.persist(s2);

// Create course and link students
        Course c1 = new Course("Mathematics");
        c1.addStudent(s1);
        c1.addStudent(s2);
        em.persist(c1); // now everything is persisted in one transaction

        em.getTransaction().commit();

// Update example
        em.getTransaction().begin();
        Student student = em.find(Student.class, s1.getId());
        student.setName("Alice Wonderland");
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
