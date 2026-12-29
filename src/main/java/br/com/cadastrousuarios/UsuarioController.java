
package br.com.cadastrousuarios;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final IdempotenciaService idempotenciaService;

    public UsuarioController(IdempotenciaService idempotenciaService) {
        this.idempotenciaService = idempotenciaService;
    }

    @PostMapping
    public ResponseEntity<Usuario> cadastrarUsuario(
            @RequestHeader("Idempotency-Key") String chave,
            @Valid @RequestBody Usuario usuario) {

        Usuario resultado = idempotenciaService.processar(chave, usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }
}
