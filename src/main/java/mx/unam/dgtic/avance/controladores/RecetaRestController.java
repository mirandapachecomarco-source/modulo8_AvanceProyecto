package mx.unam.dgtic.avance.controladores;

import jakarta.validation.Valid;
import mx.unam.dgtic.avance.dto.RecetaRequest;
import mx.unam.dgtic.avance.dto.RecetaResponse;
import mx.unam.dgtic.avance.excepciones.RecursoNoEncontradoException;
import mx.unam.dgtic.avance.modelos.Receta;
import mx.unam.dgtic.avance.modelos.Usuario;
import mx.unam.dgtic.avance.repositorios.RecetaRepository;
import mx.unam.dgtic.avance.repositorios.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaRestController {
	private final RecetaRepository recetas;
	private final UsuarioRepository usuarios;

	public RecetaRestController(RecetaRepository recetas, UsuarioRepository usuarios) {
		this.recetas = recetas;
		this.usuarios = usuarios;
	}

	@GetMapping
	public List<RecetaResponse> listar() {
		return recetas.findAll().stream().map(this::respuesta).toList();
	}

	@GetMapping("/{id}")
	public RecetaResponse obtener(@PathVariable Long id) {
		return respuesta(buscar(id));
	}

	@PostMapping
	public ResponseEntity<RecetaResponse> crear(@Valid @RequestBody RecetaRequest solicitud) {
		Receta receta = new Receta();
		aplicar(receta, solicitud);
		Receta guardada = recetas.save(receta);
		return ResponseEntity.created(URI.create("/api/recetas/" + guardada.getId()))
				.body(respuesta(guardada));
	}

	@PutMapping("/{id}")
	public RecetaResponse actualizar(@PathVariable Long id, @Valid @RequestBody RecetaRequest solicitud) {
		Receta receta = buscar(id);
		aplicar(receta, solicitud);
		return respuesta(recetas.save(receta));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		recetas.delete(buscar(id));
		return ResponseEntity.noContent().build();
	}

	private Receta buscar(Long id) {
		return recetas.findById(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("No existe la receta con id " + id));
	}

	private void aplicar(Receta receta, RecetaRequest solicitud) {
		Usuario creador = usuarios.findById(solicitud.idUsuarioCreador())
				.orElseThrow(() -> new RecursoNoEncontradoException(
						"No existe el usuario creador con id " + solicitud.idUsuarioCreador()));
		receta.setNombre(solicitud.nombre());
		receta.setIngrediente(solicitud.ingrediente());
		receta.setCantidad(solicitud.cantidad());
		receta.setMedida(solicitud.medida());
		receta.setProcedimiento(solicitud.procedimiento());
		receta.setCostoReceta(solicitud.costoReceta());
		receta.setUsuarioCreador(creador);
	}

	private RecetaResponse respuesta(Receta receta) {
		Usuario creador = receta.getUsuarioCreador();
		return new RecetaResponse(receta.getId(), receta.getNombre(), receta.getIngrediente(),
				receta.getCantidad(), receta.getMedida(), receta.getProcedimiento(),
				receta.getCostoReceta(), creador.getId(), creador.getNombre());
	}
}
