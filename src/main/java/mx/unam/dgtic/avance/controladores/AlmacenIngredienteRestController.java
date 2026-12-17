package mx.unam.dgtic.avance.controladores;

import jakarta.validation.Valid;
import mx.unam.dgtic.avance.dto.AlmacenIngredienteRequest;
import mx.unam.dgtic.avance.dto.AlmacenIngredienteResponse;
import mx.unam.dgtic.avance.excepciones.RecursoNoEncontradoException;
import mx.unam.dgtic.avance.modelos.AlmacenIngrediente;
import mx.unam.dgtic.avance.repositorios.AlmacenIngredienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/almacen-ingredientes")
public class AlmacenIngredienteRestController {
	private final AlmacenIngredienteRepository ingredientes;

	public AlmacenIngredienteRestController(AlmacenIngredienteRepository ingredientes) {
		this.ingredientes = ingredientes;
	}

	@GetMapping
	public List<AlmacenIngredienteResponse> listar() {
		return ingredientes.findAll().stream().map(this::respuesta).toList();
	}

	@GetMapping("/{id}")
	public AlmacenIngredienteResponse obtener(@PathVariable Long id) {
		return respuesta(buscar(id));
	}

	@PostMapping
	public ResponseEntity<AlmacenIngredienteResponse> crear(
			@Valid @RequestBody AlmacenIngredienteRequest solicitud) {
		AlmacenIngrediente ingrediente = new AlmacenIngrediente();
		aplicar(ingrediente, solicitud);
		AlmacenIngrediente guardado = ingredientes.save(ingrediente);
		return ResponseEntity.created(URI.create("/api/almacen-ingredientes/" + guardado.getId()))
				.body(respuesta(guardado));
	}

	@PutMapping("/{id}")
	public AlmacenIngredienteResponse actualizar(
			@PathVariable Long id, @Valid @RequestBody AlmacenIngredienteRequest solicitud) {
		AlmacenIngrediente ingrediente = buscar(id);
		aplicar(ingrediente, solicitud);
		return respuesta(ingredientes.save(ingrediente));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		ingredientes.delete(buscar(id));
		return ResponseEntity.noContent().build();
	}

	private AlmacenIngrediente buscar(Long id) {
		return ingredientes.findById(id).orElseThrow(
				() -> new RecursoNoEncontradoException("No existe el ingrediente con id " + id));
	}

	private void aplicar(AlmacenIngrediente ingrediente, AlmacenIngredienteRequest solicitud) {
		ingrediente.setNombre(solicitud.nombre());
		ingrediente.setPrecio(solicitud.precio());
		ingrediente.setCantidad(solicitud.cantidad());
	}

	private AlmacenIngredienteResponse respuesta(AlmacenIngrediente ingrediente) {
		return new AlmacenIngredienteResponse(ingrediente.getId(), ingrediente.getNombre(),
				ingrediente.getPrecio(), ingrediente.getCantidad());
	}
}
