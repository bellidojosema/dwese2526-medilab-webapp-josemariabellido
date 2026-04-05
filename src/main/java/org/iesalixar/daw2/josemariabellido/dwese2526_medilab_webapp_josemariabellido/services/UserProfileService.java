package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.UserProfileFormDTO;
import org.springframework.web.multipart.MultipartFile;

public interface UserProfileService {

    UserProfileFormDTO getFormByEmail(String email);

    void updateProfile(String email, UserProfileFormDTO profileDTO, MultipartFile profileImageFile);
}
