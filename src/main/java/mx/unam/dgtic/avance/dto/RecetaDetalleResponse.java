package mx.unam.dgtic.avance.dto;

import java.math.BigDecimal;

public record RecetaDetalleResponse(
		Long idDetalle,
		Long idReceta,
		String nombreReceta,
		Long idIngrediente,
		String nombreIngrediente,
		BigDecimal cantidad,
		String unidadMedida
) {
}
