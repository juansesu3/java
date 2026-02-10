package ch.tecost.prep;

import javax.persistence.EntityManager;
import java.util.List;

public class PatientRepository {

    public Patient save(EntityManager em, Patient patient) {
        em.persist(patient);
        return patient;
    }

    public List<Patient> findAll(EntityManager em) {
        return em.createQuery("SELECT p FROM Patient p ORDER BY p.id DESC", Patient.class)
                 .getResultList();
    }
}
