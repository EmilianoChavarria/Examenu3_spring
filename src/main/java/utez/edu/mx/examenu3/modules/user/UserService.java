package utez.edu.mx.examenu3.modules.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.examenu3.modules.user.User;
import utez.edu.mx.examenu3.modules.user.UserRepository;
import utez.edu.mx.examenu3.utils.APIResponse;

import java.sql.SQLException;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    public APIResponse findAll(){
        List<User>list= userRepository.findAll();
        return new APIResponse("Operación exitosa",list,false, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public APIResponse findByEmail(String email){
        try {
            User found = userRepository.findByEmail(email).orElse(null);
            if (found == null) {
                return new APIResponse("No se encotro al usuario solicitado", true, HttpStatus.NOT_FOUND);
            }
            return new APIResponse("Operación exitosa", found,false, HttpStatus.OK);
        } catch(Exception ex){
            ex.printStackTrace();
            return new APIResponse("No se pudo consultar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @Transactional(rollbackFor = {SQLException.class,Exception.class})
    public APIResponse save(User payload) {
        try {
            userRepository.save(payload);
            return new APIResponse("Operación exitosa",false, HttpStatus.CREATED);
        } catch(Exception ex){
            ex.printStackTrace();
            return new APIResponse("No se pudo guardar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse update(User payload) {
        try {
            User existingUser = userRepository.findById(payload.getId()).orElse(null);
            if (existingUser == null) {
                return new APIResponse("El usuario no existe", true, HttpStatus.NOT_FOUND);
            }

            // Actualizar campos
            existingUser.setFirstName(payload.getFirstName());
            existingUser.setSurname(payload.getSurname());
            existingUser.setLastname(payload.getLastname());
            existingUser.setPhoneNumber(payload.getPhoneNumber());
            existingUser.setEmail(payload.getEmail());
            existingUser.setPassword(payload.getPassword());
            existingUser.setRole(payload.getRole());

            userRepository.save(existingUser);
            return new APIResponse("Usuario actualizado correctamente", false, HttpStatus.OK);
        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse("Error al actualizar el usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse remove(Long id) {
        try {
            User existingUser = userRepository.findById(id).orElse(null);
            if (existingUser == null) {
                return new APIResponse("El usuario no existe", true, HttpStatus.NOT_FOUND);
            }

            userRepository.delete(existingUser);
            return new APIResponse("Usuario eliminado correctamente", false, HttpStatus.OK);
        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse("Error al eliminar el usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
