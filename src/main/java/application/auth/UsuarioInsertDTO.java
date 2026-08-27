package application.auth;

public record UsuarioInsertDTO(String nomeDeUsuario, String senha) {
    public UsuarioInsertDTO(Usuario usuario) {
        this(
            usuario.getNomeDeUsuario(),
            usuario.getSenha()
        );
    }
}
