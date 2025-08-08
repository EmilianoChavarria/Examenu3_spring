package utez.edu.mx.examenu3.modules.user;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.media.Content;
//import io.swagger.v3.oas.annotations.media.Schema;
//import io.swagger.v3.oas.annotations.responses.ApiResponse;
//import io.swagger.v3.oas.annotations.responses.ApiResponses;
//import io.swagger.v3.oas.annotations.security.SecurityRequirement;
//import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.examenu3.modules.user.User;
import utez.edu.mx.examenu3.modules.user.UserService;
import utez.edu.mx.examenu3.utils.APIResponse;

@RestController
@RequestMapping("/api/user")
@Tag(name="Controlador de usuarios",description = "Operaciones relacionadas con usuarios")
@SecurityRequirement(name="bearerAuth")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("")
    @Operation(summary = "Traer usuarios",description = "Trae a todos los usuarios registrados en el sistema.")
    @ApiResponses(value={
            @ApiResponse(
                    responseCode = "200",
                    description = "Traer todos los usuarios",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                            @Content(mediaType = "application/xml", schema = @Schema(implementation = APIResponse.class)),
                            @Content(mediaType = "application/html", schema = @Schema(implementation = APIResponse.class))
                    }
            )
    })
    public ResponseEntity<APIResponse>findAll(){
        APIResponse response = userService.findAll();
        return new ResponseEntity<>(response,response.getStatus());
    }


    @GetMapping("/{email}")
    @Operation(summary = "Traer un usuario",description = "Trae un usuario en especifico")
    @ApiResponses(value={
            @ApiResponse(
                    responseCode = "200",
                    description = "Traer al usuario solicitado",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                    }
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "No se encontro al usuario",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                    }
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "No se pudo consultar al usuario",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                    }
            )
    })
    public ResponseEntity<APIResponse>findById(@PathVariable("email")String email){
        APIResponse response = userService.findByEmail(email);
        return new ResponseEntity<>(response, response.getStatus());
    }

    @PostMapping("")
    @Operation(summary = "Guardar un usuario",description = "Registra la información de un usuario")
    @ApiResponses(value={
            @ApiResponse(
                    responseCode = "201",
                    description = "Registro exitoso del usuario",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                    }
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "No se pudo consultar al usuario",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = APIResponse.class)),
                    }
            )
    })
    public ResponseEntity<APIResponse> save(@RequestBody @Valid User payload) {
        APIResponse response = userService.save(payload);
        return new ResponseEntity<>(response, response.getStatus());
    }

    @PutMapping("")
    public ResponseEntity<APIResponse> update(@RequestBody @Valid User payload) {
        APIResponse response = userService.update(payload);
        return new ResponseEntity<>(response, response.getStatus());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> delete(@PathVariable Long id) {
        APIResponse response = userService.remove(id);
        return new ResponseEntity<>(response, response.getStatus());
    }


}
