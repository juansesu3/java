package ch.tecost.prep;

import javax.persistence.EntityManager;
import java.util.List;

public class PatientService {

    private final PatientRepository repo = new PatientRepository();

    public Patient create(String fullName, String email) {
        EntityManager em = Jpa.em();
        try {
            em.getTransaction().begin();
            Patient p = new Patient(fullName, email);
            repo.save(em, p);
            em.getTransaction().commit();
            return p;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public List<Patient> list() {
        EntityManager em = Jpa.em();
        try {
            return repo.findAll(em);
        } finally {
            em.close();
        }
    }
}
