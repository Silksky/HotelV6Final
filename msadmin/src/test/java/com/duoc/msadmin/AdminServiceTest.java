package com.duoc.msadmin;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.duoc.msadmin.model.Admin;
import com.duoc.msadmin.repository.AdminRepository;
import com.duoc.msadmin.service.AdminService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AdminServiceTest {

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private AdminService adminService;

    @Test
    void debeLanzarExcepcionSiAdminYaExiste() {

        Admin admin = new Admin();
        admin.setNombre("Administrador");

        when(adminRepository.existsByNombre("Administrador"))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            adminService.crearAdmin(admin);
        });

        verify(adminRepository).existsByNombre("Administrador");
        verify(adminRepository, never()).save(any(Admin.class));
    }

    @Test
    void debeCrearAdminCorrectamente() {

        Admin admin = new Admin();
        admin.setNombre("Administrador");

        when(adminRepository.existsByNombre("Administrador"))
                .thenReturn(false);

        when(adminRepository.save(any(Admin.class)))
                .thenReturn(admin);

        Admin resultado = adminService.crearAdmin(admin);

        assertNotNull(resultado);

        verify(adminRepository).existsByNombre("Administrador");
        verify(adminRepository).save(admin);
    }
}