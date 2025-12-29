package com.school.internship.service;

import com.school.internship.dao.StudentDAO;
import com.school.internship.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class StudentService {

    @Inject
    private StudentDAO studentDAO;

    /**
     * Créer un étudiant
     */
    public Student createStudent(Student student) {
        // Validation métier : email unique
        if (studentDAO.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Un étudiant avec cet email existe déjà");
        }
        return studentDAO.save(student);
    }

    /**
     * Récupérer un étudiant par ID
     */
    public Optional<Student> getStudentById(Long id) {
        return studentDAO.findById(id);
    }

    /**
     * Récupérer tous les étudiants
     */
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    /**
     * Mettre à jour un étudiant
     */
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable"));

        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPromotion(updatedStudent.getPromotion());

        return studentDAO.save(existing);
    }

    /**
     * Supprimer un étudiant
     */
    public void deleteStudent(Long id) {
        studentDAO.deleteById(id);
    }

    /**
     * Trouver par promotion
     */
    public List<Student> getStudentsByPromotion(String promotion) {
        return studentDAO.findByPromotion(promotion);
    }
}
