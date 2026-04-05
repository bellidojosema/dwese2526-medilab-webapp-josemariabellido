package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;
import java.util.Map;

public interface AppUrlService {
    String buildResetUrl(String rawToken);
    String buildUrl(String path, Map<String, String> queryParams);
}
