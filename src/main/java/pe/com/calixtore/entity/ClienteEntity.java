package pe.com.calixtore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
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
@Entity(name = "ClienteEntity")
@Table(
    name = "Cliente",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_cliente_documento",
            columnNames = "documento_identidad"),
        @UniqueConstraint(
            name = "uk_cliente_correo",
            columnNames = "correo")
    })
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "nombres", length = 100, nullable = false)
    private String nombres;

    @Column(name = "apellidos", length = 100, nullable = false)
    private String apellidos;

    @Column(name = "documento_identidad", length = 20, nullable = false)
    private String documentoIdentidad;

    @Column(name = "direccion", length = 255, nullable = false)
    private String direccion;

    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    @Column(name = "correo", length = 150, nullable = false)
    private String correo;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;
}
