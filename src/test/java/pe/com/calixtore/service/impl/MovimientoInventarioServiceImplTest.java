package pe.com.calixtore.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import pe.com.calixtore.dto.MovimientoInventarioDto;
import pe.com.calixtore.entity.FiguraEntity;
import pe.com.calixtore.entity.TipoMovimiento;
import pe.com.calixtore.entity.UsuarioEntity;
import pe.com.calixtore.repository.FiguraRepository;
import pe.com.calixtore.repository.MovimientoInventarioRepository;
import pe.com.calixtore.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class MovimientoInventarioServiceImplTest {

    @Mock
    private MovimientoInventarioRepository movimientoRepository;

    @Mock
    private FiguraRepository figuraRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private MovimientoInventarioServiceImpl service;

    @Test
    void ajusteDejaStockObjetivoYRegistraDiferenciaAbsoluta() {
        var figura = FiguraEntity.builder()
            .idFigura(1)
            .nombre("Figura prueba")
            .stockActual(5)
            .estado(true)
            .build();
        var usuario = UsuarioEntity.builder()
            .idUsuario(2)
            .nombreUsuario("almacen1")
            .estado(true)
            .build();

        when(figuraRepository.findByIdForUpdate(1))
            .thenReturn(Optional.of(figura));
        when(usuarioRepository.findById(2))
            .thenReturn(Optional.of(usuario));
        when(figuraRepository.save(any())).thenAnswer(
            invocation -> invocation.getArgument(0));
        when(movimientoRepository.save(any())).thenAnswer(
            invocation -> invocation.getArgument(0));

        var result = service.registrar(new MovimientoInventarioDto.Request(
            1,
            2,
            TipoMovimiento.AJUSTE,
            8,
            "Conteo físico"));

        assertThat(figura.getStockActual()).isEqualTo(8);
        assertThat(result.cantidad()).isEqualTo(3);
        assertThat(result.observacion()).contains("5 -> 8");
        verify(movimientoRepository).save(any());
    }
}
