package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

/**
 * Repositorio de acceso a datos para la entidad {@link Role}.
 * <p>
 * Extiende {@link JpaRepository} para proporcionar operaciones CRUD
 * estándar y consultas basadas en convenciones de Spring Data.
 */
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Recupera los roles cuyos identificadores estén incluidos en el conjunto dado.
     *
     * @param ids conjunto de identificadores de roles
     * @return lista de roles encontrados
     */
    List<Role> findByIdIn(Set<Long> ids);

}
