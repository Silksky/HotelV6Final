package com.duoc.mscheckout;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.duoc.mscheckout.client.HabitacionClient;
import com.duoc.mscheckout.client.HuespedClient;
import com.duoc.mscheckout.model.Checkout;
import com.duoc.mscheckout.repository.CheckoutRepository;
import com.duoc.mscheckout.service.CheckoutService;

@ExtendWith(MockitoExtension.class)
public class CheckoutServiceTest {

    @Mock
    private CheckoutRepository checkoutRepository;

    @Mock
    private HuespedClient huespedClient;

    @Mock
    private HabitacionClient habitacionClient;

    @InjectMocks
    private CheckoutService checkoutService;

    @Test
    void debeLanzarExcepcionSiHabitacionYaTieneCheckout() {

        Checkout checkout = new Checkout();
        checkout.setIdHabitacion(1);
        checkout.setIdHuesped(1);

        when(checkoutRepository.existsByIdHabitacion(1))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            checkoutService.crearCheckout(checkout);
        });

        verify(checkoutRepository).existsByIdHabitacion(1);
        verify(checkoutRepository, never()).save(any(Checkout.class));
    }

    @Test
    void debeCrearCheckoutCorrectamente() {

        Checkout checkout = new Checkout();

        checkout.setIdHabitacion(1);
        checkout.setIdHuesped(1);
        checkout.setFechaSalida(LocalDateTime.now());
        checkout.setObservaciones("Salida normal");
        checkout.setMontoPagado(150.0);

        when(checkoutRepository.existsByIdHabitacion(1))
                .thenReturn(false);

        // Simulamos que Feign encuentra la habitación y el huésped
        when(habitacionClient.buscarHabitacionPorId(1))
                .thenReturn(new Object());

        when(huespedClient.buscarHuespedPorId(1))
                .thenReturn(new Object());

        when(checkoutRepository.save(any(Checkout.class)))
                .thenReturn(checkout);

        Checkout resultado = checkoutService.crearCheckout(checkout);

        assertNotNull(resultado);

        verify(habitacionClient).buscarHabitacionPorId(1);
        verify(huespedClient).buscarHuespedPorId(1);
        verify(checkoutRepository).save(checkout);
    }
}