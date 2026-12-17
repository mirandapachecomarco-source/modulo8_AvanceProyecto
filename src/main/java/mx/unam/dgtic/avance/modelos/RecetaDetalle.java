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
@Table(name = "receta_detalle")
@Getter
@Setter
@NoArgsConstructor
public class RecetaDetalle {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_detalle")
	private Long idDetalle;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "id_receta", nullable = false)
	private Receta receta;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "id_ingrediente", nullable = false)
	private AlmacenIngrediente ingrediente;

	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal cantidad;

	@Column(name = "unidad_medida", nullable = false, length = 40)
	private String unidadMedida;
}
