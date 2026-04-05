package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    boolean existsByDni(String dni);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByNombre(String nombre);

    @Override
    Optional<Medico> findById(Long id);

    @Query("SELECT t FROM Medico t LEFT JOIN FETCH t.citas WHERE t.id = :id")
    Optional<Medico> findByIdWithCitas(@Param("id") Long id);
}
