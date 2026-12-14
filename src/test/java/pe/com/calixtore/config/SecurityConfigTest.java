package pe.com.calixtore.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SecurityConfigTest {

    private final SecurityConfig config = new SecurityConfig();

    @Test
    void aceptaContraseñasLegacySinPrefijo() {
        var encoder = config.passwordEncoder();

        assertThat(encoder.matches("admin123", "admin123")).isTrue();
        assertThat(encoder.matches("admin123", "{noop}admin123")).isTrue();
        assertThat(encoder.matches("admin123", "otra")).isFalse();
    }

    @Test
    void codificaNuevasContraseñasConPrefijo() {
        var encoder = config.passwordEncoder();

        var encoded = encoder.encode("admin123");

        assertThat(encoded).startsWith("{bcrypt}");
        assertThat(encoder.matches("admin123", encoded)).isTrue();
    }
}
