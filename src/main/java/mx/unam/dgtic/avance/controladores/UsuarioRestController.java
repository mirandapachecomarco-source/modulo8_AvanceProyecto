package mx.unam.dgtic.avance.controladores;

import jakarta.validation.Valid;
import mx.unam.dgtic.avance.dto.UsuarioRequest;
import mx.unam.dgtic.avance.dto.UsuarioResponse;
import mx.unam.dgtic.avance.excepciones.RecursoNoEncontradoException;
import mx.unam.dgtic.avance.modelos.Usuario;
import mx.unam.dgtic.avance.repositorios.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRestController {
	private final UsuarioRepository usuarios;

	public UsuarioRestController(UsuarioRepository usuarios) {
		this.usuarios = usuarios;
	}

	@GetMapping
	public List<UsuarioResponse> listar() {
		return usuarios.findAll().stream().map(this::respuesta).toList();
	}

	@GetMapping("/{id}")
	public UsuarioResponse obtener(@PathVariable Long id) {
		return respuesta(buscar(id));
	}

	@PostMapping
	public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest solicitud) {
		Usuario usuario = new Usuario();
		aplicar(usuario, solicitud);
		Usuario guardado = usuarios.save(usuario);
		return ResponseEntity.created(URI.create("/api/usuarios/" + guardado.getId()))
				.body(respuesta(guardado));
	}

	@PutMapping("/{id}")
	public UsuarioResponse actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest solicitud) {
		Usuario usuario = buscar(id);
		aplicar(usuario, solicitud);
		return respuesta(usuarios.save(usuario));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		usuarios.delete(buscar(id));
		return ResponseEntity.noContent().build();
	}

	private Usuario buscar(Long id) {
		return usuarios.findById(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario con id " + id));
	}

	private void aplicar(Usuario usuario, UsuarioRequest solicitud) {
		usuario.setNombre(solicitud.nombre());
		usuario.setPuesto(solicitud.puesto());
		usuario.setFechaIngreso(solicitud.fechaIngreso());
	}

	private UsuarioResponse respuesta(Usuario usuario) {
		return new UsuarioResponse(usuario.getId(), usuario.getNombre(),
				usuario.getPuesto(), usuario.getFechaIngreso());
	}
}
