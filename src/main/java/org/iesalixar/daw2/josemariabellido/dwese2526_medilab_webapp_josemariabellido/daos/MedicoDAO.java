package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;

import java.util.List;

public interface MedicoDAO {

    List<Medico> listAllMedicos();
    List<Medico> listMedicosPage(int page, int size, String sortField, String sortDir);
    long countMedicos();
    void insertMedico(Medico medico);
    void updateMedico(Medico medico);
    void deleteMedico(Long id);
    Medico getMedicoById(Long id);
    boolean existsMedicoByEmail(String email);
    boolean existsMedicoByDni(String dni);
    boolean existsMedicoByEmailAndNotId(String email, Long id);
    boolean existsMedicoByDniAndNotId(String dni, Long id);
}
