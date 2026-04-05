package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;


public interface PasswordResetService {
    void requestPasswordReset(String email, String requestIp, String userAgent);
    void resetPassword(String rawToken, String newPassword);
}

