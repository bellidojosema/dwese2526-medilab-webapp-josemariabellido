package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    Page<UserDTO> list(Pageable pageable);

    UserUpdateDTO getForEdit(Long id);

    void create(UserCreateDTO dto);

    void update(UserUpdateDTO dto);

    void delete(Long id);

    UserDetailDTO getDetail(Long id);

    List<Role> listRoles();
}
