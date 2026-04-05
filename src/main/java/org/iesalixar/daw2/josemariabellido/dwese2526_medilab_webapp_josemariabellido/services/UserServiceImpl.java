package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Role;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.User;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.DuplicateResourceException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers.UserMapper;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories.RoleRepository;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public Page<UserDTO> list(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(UserMapper::toDTO);
    }

    @Override
    public UserUpdateDTO getForEdit(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("user", "id", id)
                );

        return UserMapper.toUpdateDTO(user);
    }

    @Override
    public void create(UserCreateDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "user", "email", dto.getEmail()
            );
        }

        User user = UserMapper.toEntity(dto);

        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            Set<Role> roles = new HashSet<>(roleRepository.findByIdIn(dto.getRoleIds()));
            user.setRoles(roles);
        }

        userRepository.save(user);
    }


    @Override
    public void update(UserUpdateDTO dto) {

        if (userRepository.existsByEmailAndIdNot(dto.getEmail(), dto.getId())) {
            throw new DuplicateResourceException(
                    "user", "email", dto.getEmail()
            );
        }

        User user = userRepository.findById(dto.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "user", "id", dto.getId()
                        )
                );

        UserMapper.copyToExistingEntity(dto, user);

        if (dto.getRoleIds() != null) {
            Set<Role> roles = new HashSet<>(
                    roleRepository.findByIdIn(dto.getRoleIds())
            );
            user.setRoles(roles);
        }

        userRepository.save(user);
    }


    @Override
    public void delete(Long id) {

        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("user", "id", id);
        }

        userRepository.deleteById(id);
    }

    @Override
    public UserDetailDTO getDetail(Long id) {

        User user = userRepository.findByIdWithProfile(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("user", "id", id)
                );

        return UserMapper.toDetailDTO(user);
    }

    @Override
    public List<Role> listRoles() {
        return roleRepository.findAll();
    }

}
