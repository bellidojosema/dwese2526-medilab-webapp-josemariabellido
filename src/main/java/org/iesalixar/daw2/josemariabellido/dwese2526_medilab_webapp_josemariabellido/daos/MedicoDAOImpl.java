package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class MedicoDAOImpl implements MedicoDAO {

    private static final Logger logger = LoggerFactory.getLogger(MedicoDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Medico> listAllMedicos() {
        logger.info("Listing all medicos");
        return entityManager.createQuery("SELECT m FROM Medico m ORDER BY m.apellidos, m.nombre", Medico.class)
                .getResultList();
    }

    @Override
    public List<Medico> listMedicosPage(int page, int size, String sortField, String sortDir) {
        logger.info("Listing medicos page={}, size={}, sortField={}, sortDir={}", page, size, sortField, sortDir);

        int offset = page * size;

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Medico> cq = cb.createQuery(Medico.class);
        Root<Medico> root = cq.from(Medico.class);

        Path<?> sortPath;
        switch (sortField) {
            case "idUsuario" -> sortPath = root.get("idUsuario");
            case "nombre" -> sortPath = root.get("nombre");
            case "apellidos" -> sortPath = root.get("apellidos");
            case "email" -> sortPath = root.get("email");
            default -> {
                logger.warn("Unknown sortField '{}', defaulting to 'apellidos'", sortField);
                sortPath = root.get("apellidos");
            }
        }

        boolean descending = "desc".equalsIgnoreCase(sortDir);
        Order order = descending ? cb.desc(sortPath) : cb.asc(sortPath);
        cq.select(root).orderBy(order);

        return entityManager.createQuery(cq)
                .setFirstResult(offset)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long countMedicos() {
        Long total = entityManager.createQuery("SELECT COUNT(m) FROM Medico m", Long.class)
                .getSingleResult();
        return total != null ? total : 0L;
    }

    @Override
    public void insertMedico(Medico medico) {
        logger.info("Inserting medico: {} {}", medico.getNombre(), medico.getApellidos());
        entityManager.persist(medico);
    }

    @Override
    public void updateMedico(Medico medico) {
        logger.info("Updating medico id: {}", medico.getIdUsuario());
        entityManager.merge(medico);
    }

    @Override
    public void deleteMedico(Long id) {
        Medico medico = entityManager.find(Medico.class, id);
        if (medico != null) {
            entityManager.remove(medico);
            logger.info("Deleted medico id: {}", id);
        } else {
            logger.warn("Medico id: {} not found", id);
        }
    }

    @Override
    public Medico getMedicoById(Long id) {
        return entityManager.find(Medico.class, id);
    }

    @Override
    public boolean existsMedicoByEmail(String email) {
        Long count = entityManager.createQuery("SELECT COUNT(m) FROM Medico m WHERE UPPER(m.email) = :email", Long.class)
                .setParameter("email", email.toUpperCase())
                .getSingleResult();
        return count != null && count > 0;
    }

    @Override
    public boolean existsMedicoByDni(String dni) {
        Long count = entityManager.createQuery("SELECT COUNT(m) FROM Medico m WHERE UPPER(m.dni) = :dni", Long.class)
                .setParameter("dni", dni.toUpperCase())
                .getSingleResult();
        return count != null && count > 0;
    }

    @Override
    public boolean existsMedicoByEmailAndNotId(String email, Long id) {
        Long count = entityManager.createQuery("SELECT COUNT(m) FROM Medico m WHERE UPPER(m.email) = :email AND m.idUsuario != :id", Long.class)
                .setParameter("email", email.toUpperCase())
                .setParameter("id", id)
                .getSingleResult();
        return count != null && count > 0;
    }

    @Override
    public boolean existsMedicoByDniAndNotId(String dni, Long id) {
        Long count = entityManager.createQuery("SELECT COUNT(m) FROM Medico m WHERE UPPER(m.dni) = :dni AND m.idUsuario != :id", Long.class)
                .setParameter("dni", dni.toUpperCase())
                .setParameter("id", id)
                .getSingleResult();
        return count != null && count > 0;
    }
}
