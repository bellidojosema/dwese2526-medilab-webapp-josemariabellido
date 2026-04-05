package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    boolean existsByCodigo(String codigo);
    boolean existsByCodigoAndIdNot(String codigo, Long id);
    Optional<Cita> findById(Long id);
    @Query("SELECT c FROM Cita c LEFT JOIN FETCH c.medico WHERE c.id = :id")
    Optional<Cita> findByIdWithMedicos(@Param("id") Long id);

}
