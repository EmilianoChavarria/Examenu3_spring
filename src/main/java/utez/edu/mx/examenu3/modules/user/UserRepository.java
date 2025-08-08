package utez.edu.mx.examenu3.modules.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
    List<User> findAll();
    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    User save (User client);
    @Modifying
    @Query(value="DELETE FROM client WHERE id=:id",nativeQuery = true)
    void deleteClientById(@Param("id") Long id); //Elimina un registro por su id
}
