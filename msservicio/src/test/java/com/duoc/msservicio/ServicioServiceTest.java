package com.duoc.msservicio;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.duoc.msservicio.model.Servicio;
import com.duoc.msservicio.repository.ServicioRepository;
import com.duoc.msservicio.service.ServicioService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServicioServiceTest {

    @Mock
    private ServicioRepository servicioRepository;

    @InjectMocks
    private ServicioService servicioService;

    @Test
    void debeLanzarExcepcionSiServicioYaExiste() {

        Servicio servicio = new Servicio();
        servicio.setNombre("Spa");

        when(servicioRepository.existsByNombre("Spa"))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            servicioService.crearServicio(servicio);
        });

        verify(servicioRepository).existsByNombre("Spa");
        verify(servicioRepository, never()).save(any(Servicio.class));
    }

    @Test
    void debeCrearServicioCorrectamente() {

        Servicio servicio = new Servicio();
        servicio.setNombre("Spa");

        when(servicioRepository.existsByNombre("Spa"))
                .thenReturn(false);

        when(servicioRepository.save(any(Servicio.class)))
                .thenReturn(servicio);

        Servicio resultado = servicioService.crearServicio(servicio);

        assertNotNull(resultado);

        verify(servicioRepository).existsByNombre("Spa");
        verify(servicioRepository).save(servicio);
    }
}