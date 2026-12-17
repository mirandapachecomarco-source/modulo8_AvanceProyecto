package mx.unam.dgtic.avance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record RecetaRequest(
		@NotBlank(message = "El nombre es obligatorio")
		@Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
		String nombre,
		@NotBlank(message = "El ingrediente principal es obligatorio")
		@Size(max = 200, message = "El ingrediente no puede exceder 200 caracteres")
		String ingrediente,
		@NotNull(message = "La cantidad es obligatoria")
		@DecimalMin(value = "0.01", message = "La cantidad debe ser mayor que cero")
		@Digits(integer = 8, fraction = 2, message = "La cantidad admite hasta 8 enteros y 2 decimales")
		BigDecimal cantidad,
		@NotBlank(message = "La unidad de medida es obligatoria")
		@Size(max = 40, message = "La unidad de medida no puede exceder 40 caracteres")
		String medida,
		@NotBlank(message = "El procedimiento es obligatorio")
		@Size(min = 10, max = 2000, message = "El procedimiento debe tener entre 10 y 2000 caracteres")
		String procedimiento,
		@NotNull(message = "El costo de la receta es obligatorio")
		@DecimalMin(value = "0.00", message = "El costo no puede ser negativo")
		@Digits(integer = 8, fraction = 2, message = "El costo admite hasta 8 enteros y 2 decimales")
		BigDecimal costoReceta,
		@NotNull(message = "El identificador del usuario creador es obligatorio")
		@Positive(message = "El identificador del usuario creador debe ser positivo")
		Long idUsuarioCreador
) {
}
