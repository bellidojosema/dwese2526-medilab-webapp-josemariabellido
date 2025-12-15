package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;

import java.util.List;

public interface CitaDAO {
    List<Cita> listAllCitas();
    List<Cita> listCitasPage(int page, int size, String sortField, String sortDir);
    long countCitas();
    void insertCita(Cita cita);
    void updateCita(Cita cita);
    void deleteCita(Long id);
    Cita getCitaById(Long id);
    boolean existsCitaByCodigo(String codigo);
    boolean existsCitaByCodigoAndNotId(String codigo, Long id);
    List<Cita> listCitasByMedico(Medico medico);
}
