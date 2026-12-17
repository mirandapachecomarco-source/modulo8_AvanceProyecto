package mx.unam.dgtic.avance.repositorios;

import mx.unam.dgtic.avance.modelos.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
}
