package application.auth;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioDTO insert(UsuarioInsertDTO dados) {
        Optional<Usuario> resultado = usuarioRepo.findByNomeDeUsuario(dados.nomeDeUsuario());

        if (resultado.isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Nome de usuário já está em uso!");
        }

        Usuario usuario = new Usuario();
        usuario.setNomeDeUsuario(dados.nomeDeUsuario());
        usuario.setSenha(passwordEncoder.encode(dados.senha()));

        return new UsuarioDTO(usuarioRepo.save(usuario));
    }
}
