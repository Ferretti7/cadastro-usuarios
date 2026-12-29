
package br.com.cadastrousuarios;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@Service
public class IdempotenciaService {

    private final Map<String, Usuario> requisicoes = new HashMap<>();

    public synchronized Usuario processar(String chave, Usuario usuario) {

        if (chave == null || chave.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A chave de idempotência é obrigatória."
            );
        }

        Usuario usuarioExistente = requisicoes.get(chave);

        if (usuarioExistente != null) {

            boolean mesmosDados =
                    usuarioExistente.getNome().equals(usuario.getNome())
                            && usuarioExistente.getIdade().equals(usuario.getIdade());

            if (mesmosDados) {
                return usuarioExistente;
            }

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A chave já foi utilizada com outros dados."
            );
        }

        requisicoes.put(chave, usuario);

        return usuario;
    }
}
