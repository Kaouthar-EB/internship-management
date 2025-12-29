package com.school.internship.dao;

import com.school.internship.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.Optional;

@ApplicationScoped
public class StudentDAO extends GenericDAO<Student> {

    public StudentDAO() {
        super(Student.class);
    }

    /**
     * Trouver un étudiant par email
     */
    public Optional<Student> findByEmail(String email) {
        TypedQuery<Student> query = em.createQuery(
                "SELECT s FROM Student s WHERE s.email = :email", Student.class);
        query.setParameter("email", email);
        return query.getResultStream().findFirst();
    }

    /**
     * Trouver les étudiants par promotion
     */
    public java.util.List<Student> findByPromotion(String promotion) {
        TypedQuery<Student> query = em.createQuery(
                "SELECT s FROM Student s WHERE s.promotion = :promotion", Student.class);
        query.setParameter("promotion", promotion);
        return query.getResultList();
    }
}
