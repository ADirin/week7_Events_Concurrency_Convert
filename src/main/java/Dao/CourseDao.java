package Dao;

import Entity.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CourseDao {

    private final EntityManager em;

    public CourseDao(EntityManager em) {
        this.em = em;
    }

    public void save(Course course) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(course);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public Course findById(Long id) {
        return em.find(Course.class, id);
    }
}
