package pe.com.calixtore.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "FiguraEntity")
@Table(
    name = "Figura",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_figura_franquicia_linea_nombre",
        columnNames = {"id_franquicia", "id_linea", "nombre"}),
    indexes = {
        @Index(name = "idx_figura_nombre", columnList = "nombre"),
        @Index(name = "idx_figura_personaje", columnList = "personaje"),
        @Index(name = "idx_figura_franquicia", columnList = "id_franquicia"),
        @Index(name = "idx_figura_linea", columnList = "id_linea")
    })
public class FiguraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_figura")
    private Integer idFigura;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_franquicia", nullable = false)
    private FranquiciaEntity franquicia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_linea", nullable = false)
    private LineaEntity linea;

    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @Column(name = "personaje", length = 150, nullable = false)
    private String personaje;

    @Column(name = "escala", length = 20, nullable = false)
    private String escala;

    @Column(name = "precio", precision = 10, scale = 2, nullable = false)
    private BigDecimal precio;

    @Builder.Default
    @Column(name = "stock_actual", nullable = false)
    private Integer stockActual = 0;

    @Column(name = "imagen_url", columnDefinition = "TEXT")
    private String imagenUrl;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;

    @Builder.Default
    @Version
    @Column(name = "version", nullable = false)
    private Integer version = 0;
}
