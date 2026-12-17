package mx.unam.dgtic.avance.controladores;

import jakarta.validation.Valid;
import mx.unam.dgtic.avance.dto.RecetaDetalleRequest;
import mx.unam.dgtic.avance.dto.RecetaDetalleResponse;
import mx.unam.dgtic.avance.excepciones.RecursoNoEncontradoException;
import mx.unam.dgtic.avance.modelos.AlmacenIngrediente;
import mx.unam.dgtic.avance.modelos.Receta;
import mx.unam.dgtic.avance.modelos.RecetaDetalle;
import mx.unam.dgtic.avance.repositorios.AlmacenIngredienteRepository;
import mx.unam.dgtic.avance.repositorios.RecetaDetalleRepository;
import mx.unam.dgtic.avance.repositorios.RecetaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/receta-detalles")
public class RecetaDetalleRestController {
	private final RecetaDetalleRepository detalles;
	private final RecetaRepository recetas;
	private final AlmacenIngredienteRepository ingredientes;

	public RecetaDetalleRestController(RecetaDetalleRepository detalles, RecetaRepository recetas,
			AlmacenIngredienteRepository ingredientes) {
		this.detalles = detalles;
		this.recetas = recetas;
		this.ingredientes = ingredientes;
	}

	@GetMapping
	public List<RecetaDetalleResponse> listar() {
		return detalles.findAll().stream().map(this::respuesta).toList();
	}

	@GetMapping("/{id}")
	public RecetaDetalleResponse obtener(@PathVariable Long id) {
		return respuesta(buscar(id));
	}

	@PostMapping
	public ResponseEntity<RecetaDetalleResponse> crear(@Valid @RequestBody RecetaDetalleRequest solicitud) {
		RecetaDetalle detalle = new RecetaDetalle();
		aplicar(detalle, solicitud);
		RecetaDetalle guardado = detalles.save(detalle);
		return ResponseEntity.created(URI.create("/api/receta-detalles/" + guardado.getIdDetalle()))
				.body(respuesta(guardado));
	}

	@PutMapping("/{id}")
	public RecetaDetalleResponse actualizar(
			@PathVariable Long id, @Valid @RequestBody RecetaDetalleRequest solicitud) {
		RecetaDetalle detalle = buscar(id);
		aplicar(detalle, solicitud);
		return respuesta(detalles.save(detalle));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		detalles.delete(buscar(id));
		return ResponseEntity.noContent().build();
	}

	private RecetaDetalle buscar(Long id) {
		return detalles.findById(id).orElseThrow(
				() -> new RecursoNoEncontradoException("No existe el detalle con id " + id));
	}

	private void aplicar(RecetaDetalle detalle, RecetaDetalleRequest solicitud) {
		Receta receta = recetas.findById(solicitud.idReceta())
				.orElseThrow(() -> new RecursoNoEncontradoException(
						"No existe la receta con id " + solicitud.idReceta()));
		AlmacenIngrediente ingrediente = ingredientes.findById(solicitud.idIngrediente())
				.orElseThrow(() -> new RecursoNoEncontradoException(
						"No existe el ingrediente con id " + solicitud.idIngrediente()));
		detalle.setReceta(receta);
		detalle.setIngrediente(ingrediente);
		detalle.setCantidad(solicitud.cantidad());
		detalle.setUnidadMedida(solicitud.unidadMedida());
	}

	private RecetaDetalleResponse respuesta(RecetaDetalle detalle) {
		return new RecetaDetalleResponse(detalle.getIdDetalle(),
				detalle.getReceta().getId(), detalle.getReceta().getNombre(),
				detalle.getIngrediente().getId(), detalle.getIngrediente().getNombre(),
				detalle.getCantidad(), detalle.getUnidadMedida());
	}
}
