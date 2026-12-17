package mx.unam.dgtic.avance.excepciones;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

	private ResponseEntity<Map<String, Object>> respuesta(
			HttpStatus estado, String error, String mensaje,
			HttpServletRequest solicitud, List<String> detalles) {
		Map<String, Object> cuerpo = Map.of(
				"timestamp", Instant.now().toString(),
				"status", estado.value(),
				"error", error,
				"mensaje", mensaje,
				"path", solicitud.getRequestURI(),
				"method", solicitud.getMethod(),
				"detalles", detalles
		);
		return ResponseEntity.status(estado).body(cuerpo);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> manejarValidaciones(
			MethodArgumentNotValidException excepcion, HttpServletRequest solicitud) {
		List<String> detalles = excepcion.getBindingResult().getAllErrors().stream()
				.map(error -> error instanceof FieldError campo
						? campo.getField() + ": " + campo.getDefaultMessage()
						: error.getDefaultMessage())
				.toList();
		return respuesta(HttpStatus.BAD_REQUEST, "Error de validacion",
				"Los datos enviados no son validos", solicitud, detalles);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> manejarJsonInvalido(
			HttpMessageNotReadableException excepcion, HttpServletRequest solicitud) {
		return respuesta(HttpStatus.BAD_REQUEST, "JSON no valido",
				"El cuerpo de la peticion no se puede interpretar", solicitud,
				List.of("Verifica el formato JSON y los tipos de sus campos"));
	}

	@ExceptionHandler(RecursoNoEncontradoException.class)
	public ResponseEntity<Map<String, Object>> manejarNoEncontrado(
			RecursoNoEncontradoException excepcion, HttpServletRequest solicitud) {
		return respuesta(HttpStatus.NOT_FOUND, "Recurso no encontrado",
				excepcion.getMessage(), solicitud, List.of());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> manejarIntegridad(
			DataIntegrityViolationException excepcion, HttpServletRequest solicitud) {
		return respuesta(HttpStatus.CONFLICT, "Conflicto de integridad",
				"No se puede completar la operacion porque el registro esta relacionado con otros datos",
				solicitud, List.of("Verifica las relaciones antes de actualizar o eliminar el registro"));
	}
}
