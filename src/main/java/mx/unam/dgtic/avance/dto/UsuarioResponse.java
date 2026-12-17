package mx.unam.dgtic.avance.dto;

import java.time.LocalDate;

public record UsuarioResponse(Long id, String nombre, String puesto, LocalDate fechaIngreso) {
}
