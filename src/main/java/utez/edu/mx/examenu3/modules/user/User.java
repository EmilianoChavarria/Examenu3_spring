package utez.edu.mx.examenu3.modules.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import utez.edu.mx.examenu3.modules.rol.Role;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Column(name = "firstName", nullable = false)
    private String firstName;

    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Column(name = "surname", nullable = false)
    private String surname;
    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Column(name = "lastname", nullable = false)
    private String lastname;

    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Column(name = "phoneNumber", nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Email(message = "El formato del correo electrónico es inválido")
    @Column(name = "email", nullable = false)
    private String email;

    @NotBlank(message = "Favor de no dejar los datos en blanco")
    @Column(name = "password", nullable = false)
    private String password;


    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    public User() {
    }

    public User(Long id, String firstName, String surname, String lastname, String phoneNumber, String email, String password, Role role) {
        this.id = id;
        this.firstName = firstName;
        this.surname = surname;
        this.lastname = lastname;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.password = password;
        this.role = role;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}


