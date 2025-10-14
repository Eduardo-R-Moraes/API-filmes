package application.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Não existe um padrão mandatório
// então o nome da classe pode ter qualquer nome.

// Alias, nem é necessário ter uma classe para isso porque
// vamos ensinar ao springsecurity a ler os atributos.


@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(
        name = "nome_de_usuario",
        nullable = false,
        unique = true
    )
    private String nomeDeUsuario;

    @Column(nullable = false)
    private String senha;
}
