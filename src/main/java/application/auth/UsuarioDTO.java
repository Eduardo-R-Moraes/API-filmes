package application.auth;

public record UsuarioDTO(long id, String nomeDeUsuario) {
    UsuarioDTO(Usuario usuario) {
        this(
            usuario.getId(), 
            usuario.getNomeDeUsuario()
        );
    }
}
