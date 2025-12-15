package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class CitaDAOImpl implements CitaDAO {

    private static final Logger logger = LoggerFactory.getLogger(CitaDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Cita> listAllCitas() {
        logger.info("Listing all citas");
        return entityManager.createQuery("SELECT c FROM Cita c ORDER BY c.fechaHora", Cita.class)
                .getResultList();
    }

    @Override
    public List<Cita> listCitasPage(int page, int size, String sortField, String sortDir) {
        logger.info("Listing citas page={}, size={}, sortField={}, sortDir={}", page, size, sortField, sortDir);

        int offset = page * size;

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Cita> cq = cb.createQuery(Cita.class);
        Root<Cita> root = cq.from(Cita.class);

        Path<?> sortPath;
        switch (sortField) {
            case "idCita" -> sortPath = root.get("idCita");
            case "codigo" -> sortPath = root.get("codigo");
            case "fechaHora" -> sortPath = root.get("fechaHora");
            case "tipoPrueba" -> sortPath = root.get("tipoPrueba");
            case "medico" -> sortPath = root.get("medico").get("apellidos"); // Ordenamos por apellidos del medico
            default -> {
                logger.warn("Unknown sortField '{}', defaulting to 'fechaHora'", sortField);
                sortPath = root.get("fechaHora");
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
    public long countCitas() {
        Long total = entityManager.createQuery("SELECT COUNT(c) FROM Cita c", Long.class)
                .getSingleResult();
        return total != null ? total : 0L;
    }

    @Override
    public void insertCita(Cita cita) {
        logger.info("Inserting cita: codigo={}, medico={}", cita.getCodigo(), cita.getMedico().getApellidos());
        entityManager.persist(cita);
    }

    @Override
    public void updateCita(Cita cita) {
        logger.info("Updating cita id: {}", cita.getIdCita());
        entityManager.merge(cita);
    }

    @Override
    public void deleteCita(Long id) {
        Cita cita = entityManager.find(Cita.class, id);
        if (cita != null) {
            entityManager.remove(cita);
            logger.info("Deleted cita id: {}", id);
        } else {
            logger.warn("Cita id: {} not found", id);
        }
    }

    @Override
    public Cita getCitaById(Long id) {
        return entityManager.find(Cita.class, id);
    }

    @Override
    public boolean existsCitaByCodigo(String codigo) {
        Long count = entityManager.createQuery(
                        "SELECT COUNT(c) FROM Cita c WHERE UPPER(c.codigo) = :codigo", Long.class)
                .setParameter("codigo", codigo.toUpperCase())
                .getSingleResult();
        return count != null && count > 0;
    }

    @Override
    public boolean existsCitaByCodigoAndNotId(String codigo, Long id) {
        Long count = entityManager.createQuery(
                        "SELECT COUNT(c) FROM Cita c WHERE UPPER(c.codigo) = :codigo AND c.idCita != :id", Long.class)
                .setParameter("codigo", codigo.toUpperCase())
                .setParameter("id", id)
                .getSingleResult();
        return count != null && count > 0;
    }

    @Override
    public List<Cita> listCitasByMedico(Medico medico) {
        logger.info("Listing citas for medico id: {}", medico.getIdUsuario());
        return entityManager.createQuery(
                        "SELECT c FROM Cita c WHERE c.medico = :medico ORDER BY c.fechaHora", Cita.class)
                .setParameter("medico", medico)
                .getResultList();
    }
}
