package mx.unam.dgtic.avance.dto;

import java.math.BigDecimal;

public record AlmacenIngredienteResponse(Long id, String nombre, BigDecimal precio, BigDecimal cantidad) {
}
