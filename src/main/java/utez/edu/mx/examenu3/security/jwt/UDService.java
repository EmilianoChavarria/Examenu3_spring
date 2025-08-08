package utez.edu.mx.examenu3.security.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import utez.edu.mx.examenu3.modules.user.User;
import utez.edu.mx.examenu3.modules.user.UserRepository;

import java.util.Collections;

//Tercer paso: Crear nuestro servicio de gestión de autoridades
@Service
public class UDService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User found = userRepository.findByEmail(email).orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado con email: " + email));

        return UserDetailsImpl.build(found);
    }
}



