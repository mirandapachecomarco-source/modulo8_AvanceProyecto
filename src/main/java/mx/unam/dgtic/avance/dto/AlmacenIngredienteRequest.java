package mx.unam.dgtic.avance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record AlmacenIngredienteRequest(
		@NotBlank(message = "El nombre es obligatorio")
		@Size(min = 2, max = 120, message = "El nombre debe tener entre 2 y 120 caracteres")
		String nombre,
		@NotNull(message = "El precio es obligatorio")
		@DecimalMin(value = "0.00", message = "El precio no puede ser negativo")
		@Digits(integer = 8, fraction = 2, message = "El precio admite hasta 8 enteros y 2 decimales")
		BigDecimal precio,
		@NotNull(message = "La cantidad es obligatoria")
		@DecimalMin(value = "0.00", message = "La cantidad no puede ser negativa")
		@Digits(integer = 8, fraction = 2, message = "La cantidad admite hasta 8 enteros y 2 decimales")
		BigDecimal cantidad
) {
}
