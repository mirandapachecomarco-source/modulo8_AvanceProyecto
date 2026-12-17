package mx.unam.dgtic.avance.dto;

import java.math.BigDecimal;

public record RecetaResponse(
		Long id,
		String nombre,
		String ingrediente,
		BigDecimal cantidad,
		String medida,
		String procedimiento,
		BigDecimal costoReceta,
		Long idUsuarioCreador,
		String nombreUsuarioCreador
) {
}
