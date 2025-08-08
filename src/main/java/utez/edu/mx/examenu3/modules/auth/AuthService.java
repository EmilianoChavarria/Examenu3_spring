package utez.edu.mx.examenu3.modules.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.examenu3.modules.auth.dto.LoginRequestDTO;
import utez.edu.mx.examenu3.modules.user.User;
import utez.edu.mx.examenu3.modules.user.UserRepository;
import utez.edu.mx.examenu3.security.jwt.JWTUtils;
import utez.edu.mx.examenu3.security.jwt.UDService;
import utez.edu.mx.examenu3.utils.APIResponse;

import java.sql.SQLException;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UDService udService;

    @Autowired
    private JWTUtils jwtUtils;

    @Transactional(readOnly = true)
    public APIResponse doLogin(LoginRequestDTO payload) {
        try {
            User found = userRepository.findByEmail(payload.getEmail()).orElse(null);
            if (found == null) return new APIResponse("Usuario no encontrado", true, HttpStatus.NOT_FOUND);

//            if (!PasswordEncoder.verifyPassword(payload.getPassword(), found.getPassword()))
//                return new APIResponse("Las contrasenas no coniciden", true, HttpStatus.BAD_REQUEST);

            UserDetails ud = udService.loadUserByUsername(found.getEmail());
            String token = jwtUtils.generateToken(ud);
            return new APIResponse("Operacion exitosa", token, false, HttpStatus.OK);
        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse(
                    "Error al iniciar sesion",
                    true,
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Transactional(rollbackFor = {SQLException.class,Exception.class})
    public APIResponse register (User payload){
        try {
            User found= userRepository.findByEmail(payload.getEmail()).orElse(null);
            if(found != null) return new APIResponse("El usuario ya existe", true, HttpStatus.BAD_REQUEST);

//            payload.setPassword(PasswordEncoder.encondePassword(payload.getPassword()));
            userRepository.save(payload);
            return new APIResponse("Operación exitosa", false, HttpStatus.CREATED);
        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse(
                    "Error al registrar al usuario",
                    true,
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}