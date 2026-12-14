package pe.com.calixtore.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.calixtore.repository.UsuarioRepository;

@Service
public class CalixtoreUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CalixtoreUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) {
        var usuario = usuarioRepository.findByNombreUsuarioIgnoreCase(username)
            .orElseThrow(() -> new UsernameNotFoundException(
                "Usuario no encontrado: " + username));
        return new CalixtoreUserDetails(usuario);
    }
}
