package mx.unam.dgtic.avance.repositorios;

import mx.unam.dgtic.avance.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
