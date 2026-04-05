package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.controllers;


import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.DuplicateResourceException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services.CitaService;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services.MedicoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.*;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CitaControllerTest {

    @Mock
    private CitaService citaService;

    @Mock
    private MedicoService medicoService;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private CitaController controller;

    private final Locale locale = new Locale("es");

    // =========================
    // GET /citas/new
    // =========================

    @Test
    void showNewForm_ok() {
        Model model = new ExtendedModelMap();

        when(medicoService.list(Pageable.unpaged()))
                .thenReturn(Page.empty());

        String view = controller.showNewForm(model, locale);

        assertEquals("views/cita/cita-form", view);
        assertTrue(model.containsAttribute("cita"));
        assertTrue(model.containsAttribute("listMedicos"));
        verify(medicoService).list(Pageable.unpaged());
    }

    // =========================
    // GET /citas/edit
    // =========================

    @Test
    void showEditForm_ok() {
        Model model = new ExtendedModelMap();
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(citaService.getForEdit(1L))
                .thenReturn(new CitaUpdateDTO());
        when(medicoService.list(Pageable.unpaged()))
                .thenReturn(Page.empty());

        String view = controller.showEditForm(1L, model, redirect, locale);

        assertEquals("views/cita/cita-form", view);
        assertTrue(model.containsAttribute("cita"));
        assertTrue(model.containsAttribute("listMedicos"));
        verify(citaService).getForEdit(1L);
    }

    @Test
    void showEditForm_notFound_redirect() {
        Model model = new ExtendedModelMap();
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(citaService.getForEdit(1L))
                .thenThrow(new ResourceNotFoundException("cita", "id", 1L));
        when(messageSource.getMessage(any(), any(), eq(locale)))
                .thenReturn("error");

        String view = controller.showEditForm(1L, model, redirect, locale);

        assertEquals("redirect:/citas", view);
    }

    // =========================
    // GET /citas/detail
    // =========================

    @Test
    void showDetail_ok() {
        Model model = new ExtendedModelMap();
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(citaService.getDetail(1L))
                .thenReturn(new CitaDetailDTO());

        String view = controller.showDetail(1L, model, redirect, locale);

        assertEquals("views/cita/cita-detail", view);
        assertTrue(model.containsAttribute("cita"));
    }

    @Test
    void showDetail_notFound_redirect() {
        Model model = new ExtendedModelMap();
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(citaService.getDetail(1L))
                .thenThrow(new ResourceNotFoundException("cita", "id", 1L));
        when(messageSource.getMessage(any(), any(), eq(locale)))
                .thenReturn("error");

        String view = controller.showDetail(1L, model, redirect, locale);

        assertEquals("redirect:/citas", view);
    }

    // =========================
    // GET /citas
    // =========================

    @Test
    void listCitas_ok() {
        Model model = new ExtendedModelMap();
        Pageable pageable = PageRequest.of(0, 10);

        when(citaService.list(pageable))
                .thenReturn(Page.empty(pageable));

        String view = controller.listCitas(pageable, model);

        assertEquals("views/cita/cita-list", view);
        assertTrue(model.containsAttribute("page"));
        assertTrue(model.containsAttribute("sortParam"));
    }

    // =========================
    // POST /citas/insert
    // =========================

    @Test
    void insertCita_ok() {
        CitaCreateDTO dto = new CitaCreateDTO();
        BindingResult result = mock(BindingResult.class);
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(result.hasErrors()).thenReturn(false);

        String view = controller.insertCita(dto, result, redirect, locale);

        assertEquals("redirect:/citas", view);
        verify(citaService).create(dto);
    }

    @Test
    void insertCita_duplicate() {
        CitaCreateDTO dto = new CitaCreateDTO();
        BindingResult result = mock(BindingResult.class);
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(result.hasErrors()).thenReturn(false);
        doThrow(new DuplicateResourceException("cita", "codigo", "C001"))
                .when(citaService).create(dto);
        when(messageSource.getMessage(any(), any(), eq(locale)))
                .thenReturn("error");

        String view = controller.insertCita(dto, result, redirect, locale);

        assertEquals("redirect:/citas/new", view);
    }

    @Test
    @DisplayName("insertCita validation error -> vuelve al formulario")
    void insertCita_validationError() {
        CitaCreateDTO dto = new CitaCreateDTO();
        BindingResult result = mock(BindingResult.class);

        when(result.hasErrors()).thenReturn(true);

        RedirectAttributes redirect = new RedirectAttributesModelMap();

        String view = controller.insertCita(dto, result, redirect, locale);

        assertEquals("views/cita/cita-form", view);
        verify(citaService, never()).create(any());
    }

    // =========================
    // POST /citas/update
    // =========================

    @Test
    void updateCita_ok() {
        CitaUpdateDTO dto = new CitaUpdateDTO();
        dto.setId(1L);

        BindingResult result = mock(BindingResult.class);
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(result.hasErrors()).thenReturn(false);

        String view = controller.updateCita(dto, result, redirect, locale);

        assertEquals("redirect:/citas", view);
        verify(citaService).update(dto);
    }

    @Test
    void updateCita_notFound() {
        CitaUpdateDTO dto = new CitaUpdateDTO();
        dto.setId(1L);

        BindingResult result = mock(BindingResult.class);
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        when(result.hasErrors()).thenReturn(false);
        doThrow(new ResourceNotFoundException("cita", "id", 1L))
                .when(citaService).update(dto);
        when(messageSource.getMessage(any(), any(), eq(locale)))
                .thenReturn("error");

        String view = controller.updateCita(dto, result, redirect, locale);

        assertEquals("redirect:/citas", view);
    }

    @Test
    @DisplayName("updateCita validation error -> vuelve al formulario")
    void updateCita_validationError() {
        CitaUpdateDTO dto = new CitaUpdateDTO();
        dto.setId(1L);

        BindingResult result = mock(BindingResult.class);
        when(result.hasErrors()).thenReturn(true);

        RedirectAttributes redirect = new RedirectAttributesModelMap();

        String view = controller.updateCita(dto, result, redirect, locale);

        assertEquals("views/cita/cita-form", view);
        verify(citaService, never()).update(any());
    }

    // =========================
    // POST /citas/delete
    // =========================

    @Test
    void deleteCita_ok() {
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        String view = controller.deleteCita(1L, redirect, locale);

        assertEquals("redirect:/citas", view);
        verify(citaService).delete(1L);
    }

    @Test
    void deleteCita_notFound() {
        RedirectAttributes redirect = new RedirectAttributesModelMap();

        doThrow(new ResourceNotFoundException("cita", "id", 1L))
                .when(citaService).delete(1L);
        when(messageSource.getMessage(any(), any(), eq(locale)))
                .thenReturn("error");

        String view = controller.deleteCita(1L, redirect, locale);

        assertEquals("redirect:/citas", view);
    }
}