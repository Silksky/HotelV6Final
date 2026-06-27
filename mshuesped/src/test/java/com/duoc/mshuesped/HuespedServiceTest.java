package com.duoc.mshuesped;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.duoc.mshuesped.model.Huesped;
import com.duoc.mshuesped.repository.HuespedRepository;
import com.duoc.mshuesped.service.HuespedService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class HuespedServiceTest {

    @Mock
    private HuespedRepository huespedRepository;

    @InjectMocks
    private HuespedService huespedService;

    @Test
    void debeLanzarExcepcionSiEmailYaExiste() {

        Huesped huesped = new Huesped();
        huesped.setEmail("juan@correo.cl");
        huesped.setRut("11.111.111-1");

        when(huespedRepository.existsByEmail("juan@correo.cl"))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            huespedService.crearHuesped(huesped);
        });

        verify(huespedRepository).existsByEmail("juan@correo.cl");
        verify(huespedRepository, never()).save(any(Huesped.class));
    }

    @Test
    void debeLanzarExcepcionSiRutYaExiste() {

        Huesped huesped = new Huesped();
        huesped.setEmail("juan@correo.cl");
        huesped.setRut("11.111.111-1");

        when(huespedRepository.existsByEmail("juan@correo.cl"))
                .thenReturn(false);

        when(huespedRepository.existsByRut("11.111.111-1"))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            huespedService.crearHuesped(huesped);
        });

        verify(huespedRepository).existsByEmail("juan@correo.cl");
        verify(huespedRepository).existsByRut("11.111.111-1");
        verify(huespedRepository, never()).save(any(Huesped.class));
    }

    @Test
    void debeCrearHuespedCorrectamente() {

        Huesped huesped = new Huesped();
        huesped.setEmail("juan@correo.cl");
        huesped.setRut("11.111.111-1");

        when(huespedRepository.existsByEmail("juan@correo.cl"))
                .thenReturn(false);

        when(huespedRepository.existsByRut("11.111.111-1"))
                .thenReturn(false);

        when(huespedRepository.save(any(Huesped.class)))
                .thenReturn(huesped);

        Huesped resultado = huespedService.crearHuesped(huesped);

        assertNotNull(resultado);

        verify(huespedRepository).existsByEmail("juan@correo.cl");
        verify(huespedRepository).existsByRut("11.111.111-1");
        verify(huespedRepository).save(huesped);
    }
}