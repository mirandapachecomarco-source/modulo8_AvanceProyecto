package mx.unam.dgtic.avance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UsuarioRequest(
		@NotBlank(message = "El nombre es obligatorio")
		@Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
		String nombre,
		@NotBlank(message = "El puesto es obligatorio")
		@Size(min = 2, max = 80, message = "El puesto debe tener entre 2 y 80 caracteres")
		String puesto,
		@NotNull(message = "La fecha de ingreso es obligatoria")
		@PastOrPresent(message = "La fecha de ingreso no puede ser futura")
		LocalDate fechaIngreso
) {
}
