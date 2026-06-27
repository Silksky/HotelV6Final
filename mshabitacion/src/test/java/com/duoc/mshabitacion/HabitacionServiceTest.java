package com.duoc.mshabitacion;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.duoc.mshabitacion.model.Habitacion;
import com.duoc.mshabitacion.repository.HabitacionRepository;
import com.duoc.mshabitacion.service.HabitacionService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class HabitacionServiceTest {

    @Mock
    private HabitacionRepository habitacionRepository;

    @InjectMocks
    private HabitacionService habitacionService;

    @Test
    void debeLanzarExcepcionSiHabitacionYaExiste() {

        Habitacion habitacion = new Habitacion();
        habitacion.setNumeroHabitacion(101);

        when(habitacionRepository.existsByNumeroHabitacion(101))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            habitacionService.crearHabitacion(habitacion);
        });

        verify(habitacionRepository).existsByNumeroHabitacion(101);
        verify(habitacionRepository, never()).save(any(Habitacion.class));
    }

    @Test
    void debeCrearHabitacionCorrectamente() {

        Habitacion habitacion = new Habitacion();
        habitacion.setNumeroHabitacion(101);

        when(habitacionRepository.existsByNumeroHabitacion(101))
                .thenReturn(false);

        when(habitacionRepository.save(any(Habitacion.class)))
                .thenReturn(habitacion);

        Habitacion resultado = habitacionService.crearHabitacion(habitacion);

        assertNotNull(resultado);

        verify(habitacionRepository).existsByNumeroHabitacion(101);
        verify(habitacionRepository).save(habitacion);
    }
}