package mx.unam.dgtic.avance.modelos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "recetas")
@Getter
@Setter
@NoArgsConstructor
public class Receta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String nombre;

	@Column(nullable = false, length = 200)
	private String ingrediente;

	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal cantidad;

	@Column(nullable = false, length = 40)
	private String medida;

	@Column(nullable = false, length = 2000)
	private String procedimiento;

	@Column(name = "costo_receta", nullable = false, precision = 10, scale = 2)
	private BigDecimal costoReceta;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "id_usuario_creador", nullable = false)
	private Usuario usuarioCreador;
}
