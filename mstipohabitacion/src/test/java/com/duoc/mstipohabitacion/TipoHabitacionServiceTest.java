package com.duoc.mstipohabitacion;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.duoc.mstipohabitacion.model.TipoHabitacion;
import com.duoc.mstipohabitacion.repository.TipoHabitacionRepository;
import com.duoc.mstipohabitacion.service.TipoHabitacionService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TipoHabitacionServiceTest {

    @Mock
    private TipoHabitacionRepository tipoHabitacionRepository;

    @InjectMocks
    private TipoHabitacionService tipoHabitacionService;

    @Test
    void debeLanzarExcepcionSiTipoHabitacionYaExiste() {

        TipoHabitacion tipoHabitacion = new TipoHabitacion();
        tipoHabitacion.setNombre("Suite");

        when(tipoHabitacionRepository.existsByNombre("Suite"))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            tipoHabitacionService.crearTipoHabitacion(tipoHabitacion);
        });

        verify(tipoHabitacionRepository).existsByNombre("Suite");
        verify(tipoHabitacionRepository, never()).save(any(TipoHabitacion.class));
    }

    @Test
    void debeCrearTipoHabitacionCorrectamente() {

        TipoHabitacion tipoHabitacion = new TipoHabitacion();
        tipoHabitacion.setNombre("Suite");

        when(tipoHabitacionRepository.existsByNombre("Suite"))
                .thenReturn(false);

        when(tipoHabitacionRepository.save(any(TipoHabitacion.class)))
                .thenReturn(tipoHabitacion);

        TipoHabitacion resultado = tipoHabitacionService.crearTipoHabitacion(tipoHabitacion);

        assertNotNull(resultado);

        verify(tipoHabitacionRepository).existsByNombre("Suite");
        verify(tipoHabitacionRepository).save(tipoHabitacion);
    }
}