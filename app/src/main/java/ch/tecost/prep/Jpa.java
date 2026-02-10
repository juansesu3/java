package ch.tecost.prep;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public final class Jpa {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("tecostPU");

    private Jpa() {}

    public static EntityManager em() {
        return EMF.createEntityManager();
    }

    public static void close() {
        EMF.close();
    }
}
