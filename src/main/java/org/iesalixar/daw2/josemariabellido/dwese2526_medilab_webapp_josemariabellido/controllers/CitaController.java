package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.controllers;

import jakarta.validation.Valid;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.DuplicateResourceException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services.CitaService;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services.MedicoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private static final Logger logger = LoggerFactory.getLogger(CitaController.class);

    @Autowired
    private CitaService citaService;

    @Autowired
    private MedicoService medicoService;

    @Autowired
    private MessageSource messageSource;

    /* =========================
       FORMULARIO NUEVO
       ========================= */
    @GetMapping("/new")
    public String showNewForm(Model model, Locale locale) {
        logger.info("Mostrando formulario para nueva cita");

        try {
            List<MedicoDTO> medicos = medicoService.list(Pageable.unpaged()).toList();
            model.addAttribute("cita", new CitaCreateDTO());
            model.addAttribute("listMedicos", medicos);
        } catch (Exception e) {
            logger.error("Error cargando formulario de cita: {}", e.getMessage(), e);
            model.addAttribute("errorMessage",
                    messageSource.getMessage("msg.cita-controller.edit.error", null, locale));
        }

        return "views/cita/cita-form";
    }

    /* =========================
       FORMULARIO EDICIÓN
       ========================= */
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id,
                               Model model,
                               RedirectAttributes redirectAttributes,
                               Locale locale) {
        logger.info("Mostrando formulario de edición de la cita con ID {}", id);

        try {
            CitaUpdateDTO citaDTO = citaService.getForEdit(id);
            List<MedicoDTO> medicos = medicoService.list(Pageable.unpaged()).toList();
            model.addAttribute("cita", citaDTO);
            model.addAttribute("listMedicos", medicos);
        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage("msg.cita-controller.edit.notFound", new Object[]{id}, locale);
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/citas";
        } catch (Exception e) {
            logger.error("Error al cargar la cita {}: {}", id, e.getMessage(), e);
            model.addAttribute("errorMessage",
                    messageSource.getMessage("msg.cita-controller.edit.error", null, locale));
        }

        return "views/cita/cita-form";
    }

    /* =========================
       DETALLE
       ========================= */
    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {
        logger.info("Mostrando detalle de la cita con ID {}", id);

        try {
            CitaDetailDTO citaDTO = citaService.getDetail(id);
            model.addAttribute("cita", citaDTO);
            return "views/cita/cita-detail";
        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage("msg.cita-controller.detail.notFound", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/citas";
        } catch (Exception e) {
            logger.error("Error al obtener el detalle de la cita {}: {}", id, e.getMessage(), e);
            redirectAttributes.addFlashAttribute("errorMessage",
                    messageSource.getMessage("msg.cita-controller.detail.error", null, locale));
            return "redirect:/citas";
        }
    }

    /* =========================
       LISTADO
       ========================= */
    @GetMapping
    public String listCitas(@PageableDefault(size = 10, sort = "fechaHora", direction = Sort.Direction.ASC) Pageable pageable,
                            Model model) {
        logger.info("Listando citas... page={}, size={}, sort={}",
                pageable.getPageNumber(), pageable.getPageSize(), pageable.getSort());

        try {
            Page<CitaDTO> page = citaService.list(pageable);
            model.addAttribute("page", page);

            String sortParam = "fechaHora,asc";
            if (page.getSort().isSorted()) {
                Sort.Order order = page.getSort().iterator().next();
                sortParam = order.getProperty() + "," + order.getDirection().name().toLowerCase();
            }
            model.addAttribute("sortParam", sortParam);

        } catch (Exception e) {
            logger.error("Error al listar citas: {}", e.getMessage(), e);
            model.addAttribute("errorMessage", "Error al listar las citas.");
        }

        return "views/cita/cita-list";
    }

    /* =========================
       INSERTAR
       ========================= */
    @PostMapping("/insert")
    public String insertCita(@Valid @ModelAttribute("cita") CitaCreateDTO citaDTO,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {
        logger.info("Insertando cita con código {}", citaDTO.getCodigo());

        if (result.hasErrors()) {
            return "views/cita/cita-form";
        }

        try {
            citaService.create(citaDTO);
            return "redirect:/citas";
        } catch (DuplicateResourceException ex) {
            String errorMessage = messageSource.getMessage("msg.cita-controller.duplicate", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas/new";
        } catch (Exception e) {
            logger.error("Error al insertar cita {}: {}", citaDTO.getCodigo(), e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.cita-controller.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas/new";
        }
    }

    /* =========================
       ACTUALIZAR
       ========================= */
    @PostMapping("/update")
    public String updateCita(@Valid @ModelAttribute("cita") CitaUpdateDTO citaDTO,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {
        logger.info("Actualizando cita con ID {}", citaDTO.getId());

        if (result.hasErrors()) {
            return "views/cita/cita-form";
        }

        try {
            citaService.update(citaDTO);
            return "redirect:/citas";
        } catch (DuplicateResourceException ex) {
            String errorMessage = messageSource.getMessage("msg.cita-controller.duplicate", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas/edit?id=" + citaDTO.getId();
        } catch (ResourceNotFoundException ex) {
            String errorMessage = messageSource.getMessage("msg.cita-controller.detail.notFound", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas";
        } catch (Exception e) {
            logger.error("Error al actualizar cita {}: {}", citaDTO.getId(), e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.cita-controller.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas/edit?id=" + citaDTO.getId();
        }
    }

    /* =========================
       ELIMINAR
       ========================= */
    @PostMapping("/delete")
    public String deleteCita(@RequestParam("id") Long id,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {
        logger.info("Eliminando cita con ID {}", id);

        try {
            citaService.delete(id);
            return "redirect:/citas";
        } catch (ResourceNotFoundException ex) {
            String errorMessage = messageSource.getMessage("msg.cita-controller.detail.notFound", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas";
        } catch (Exception e) {
            logger.error("Error al eliminar cita {}: {}", id, e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.cita-controller.delete.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
            return "redirect:/citas";
        }
    }
}
