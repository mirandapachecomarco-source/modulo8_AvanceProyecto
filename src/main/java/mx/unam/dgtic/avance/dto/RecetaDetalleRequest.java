package mx.unam.dgtic.avance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record RecetaDetalleRequest(
		@NotNull(message = "El identificador de la receta es obligatorio")
		@Positive(message = "El identificador de la receta debe ser positivo")
		Long idReceta,
		@NotNull(message = "El identificador del ingrediente es obligatorio")
		@Positive(message = "El identificador del ingrediente debe ser positivo")
		Long idIngrediente,
		@NotNull(message = "La cantidad es obligatoria")
		@DecimalMin(value = "0.01", message = "La cantidad debe ser mayor que cero")
		@Digits(integer = 8, fraction = 2, message = "La cantidad admite hasta 8 enteros y 2 decimales")
		BigDecimal cantidad,
		@NotBlank(message = "La unidad de medida es obligatoria")
		@Size(max = 40, message = "La unidad de medida no puede exceder 40 caracteres")
		String unidadMedida
) {
}
