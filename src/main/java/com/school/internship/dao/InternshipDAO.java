package com.school.internship.dao;

import com.school.internship.entity.Internship;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;

@ApplicationScoped
public class InternshipDAO extends GenericDAO<Internship> {

    public InternshipDAO() {
        super(Internship.class);
    }

    /**
     * Trouver les stages d'un étudiant (avec JOIN FETCH pour éviter N+1)
     */
    public List<Internship> findByStudentId(Long studentId) {
        TypedQuery<Internship> query = em.createQuery(
                "SELECT i FROM Internship i " +
                        "JOIN FETCH i.company " +
                        "WHERE i.student.id = :studentId",
                Internship.class);
        query.setParameter("studentId", studentId);
        return query.getResultList();
    }

    /**
     * Trouver les stages d'une entreprise
     */
    public List<Internship> findByCompanyId(Long companyId) {
        TypedQuery<Internship> query = em.createQuery(
                "SELECT i FROM Internship i " +
                        "JOIN FETCH i.student " +
                        "WHERE i.company.id = :companyId",
                Internship.class);
        query.setParameter("companyId", companyId);
        return query.getResultList();
    }
}
