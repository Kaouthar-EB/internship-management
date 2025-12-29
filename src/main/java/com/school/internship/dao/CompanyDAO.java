package com.school.internship.dao;

import com.school.internship.entity.Company;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;

@ApplicationScoped
public class CompanyDAO extends GenericDAO<Company> {

    public CompanyDAO() {
        super(Company.class);
    }

    /**
     * Trouver les entreprises par secteur
     */
    public List<Company> findBySector(String sector) {
        TypedQuery<Company> query = em.createQuery(
                "SELECT c FROM Company c WHERE LOWER(c.sector) = LOWER(:sector)", Company.class);
        query.setParameter("sector", sector);
        return query.getResultList();
    }

    /**
     * Trouver les entreprises par ville
     */
    public List<Company> findByCity(String city) {
        TypedQuery<Company> query = em.createQuery(
                "SELECT c FROM Company c WHERE LOWER(c.city) = LOWER(:city)", Company.class);
        query.setParameter("city", city);
        return query.getResultList();
    }
}
