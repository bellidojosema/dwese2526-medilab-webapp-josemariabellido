package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.controllers;

import jakarta.validation.Valid;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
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

import java.util.Locale;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private static final Logger logger = LoggerFactory.getLogger(MedicoController.class);

    @Autowired
    private MedicoService medicoService;

    @Autowired
    private MessageSource messageSource;

    /* =========================
       FORMULARIO NUEVO
       ========================= */
    @GetMapping("/new")
    public String showNewForm(Model model) {
        logger.info("Mostrando formulario para nuevo medico");
        model.addAttribute("medico", new MedicoCreateDTO());
        return "views/medico/medico-form";
    }

    /* =========================
       DETALLE
       ========================= */
    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Mostrando detalle del técnico con ID {}", id);

        try {
            MedicoDetailDTO medicoDTO = medicoService.getDetail(id);
            model.addAttribute("medico", medicoDTO);
            return "views/medico/medico-detail";

        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage(
                    "msg.medico-controller.detail.notFound",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos";

        } catch (Exception e) {
            logger.error("Error al obtener el detalle del técnico {}: {}", id, e.getMessage(), e);
            String msg = messageSource.getMessage(
                    "msg.medico-controller.detail.error",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicoss";
        }
    }

    /* =========================
       FORMULARIO EDICIÓN
       ========================= */
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id,
                               Model model,
                               RedirectAttributes redirectAttributes,
                               Locale locale) {

        logger.info("Mostrando formulario de edición del técnico con ID {}", id);

        try {
            MedicoUpdateDTO medicoDTO = medicoService.getForEdit(id);
            model.addAttribute("medico", medicoDTO);
            return "views/medico/medico-form";

        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage(
                    "msg.medico.error.notfound",
                    new Object[]{id},
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos";

        } catch (Exception e) {
            logger.error("Error al cargar el técnico {}: {}", id, e.getMessage(), e);
            String msg = messageSource.getMessage(
                    "msg.medico.error.load",
                    null,
                    locale
            );
            model.addAttribute("errorMessage", msg);
            return "views/medico/medico-form";
        }
    }

    /* =========================
       LISTADO
       ========================= */
    @GetMapping
    public String listMedicos(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable,
            Model model) {

        logger.info("Listando técnicos... page={}, size={}, sort={}",
                pageable.getPageNumber(), pageable.getPageSize(), pageable.getSort());

        try {
            Page<MedicoDTO> page = medicoService.list(pageable);
            model.addAttribute("page", page);

            String sortParam = "id,asc";
            if (page.getSort().isSorted()) {
                Sort.Order order = page.getSort().iterator().next();
                sortParam = order.getProperty() + "," + order.getDirection().name().toLowerCase();
            }
            model.addAttribute("sortParam", sortParam);

        } catch (Exception e) {
            logger.error("Error al listar técnicos: {}", e.getMessage(), e);
            model.addAttribute("errorMessage", "Error al listar técnicos.");
        }

        return "views/medico/medico-list";
    }

    /* =========================
       INSERTAR
       ========================= */
    @PostMapping("/insert")
    public String insertMedico(@Valid @ModelAttribute("medico") MedicoCreateDTO medicoDTO,
                                BindingResult result,
                                RedirectAttributes redirectAttributes,
                                Locale locale) {

        logger.info("Insertando técnico con email {}", medicoDTO.getEmail());

        if (result.hasErrors()) {
            return "views/medico/medico-form";
        }

        try {
            medicoService.create(medicoDTO);
            return "redirect:/medicos";

        } catch (Exception e) {
            logger.error("Error al insertar técnico {}: {}", medicoDTO.getEmail(), e.getMessage(), e);
            String msg = messageSource.getMessage(
                    "msg.medico-controller.insert.error",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos/new";
        }
    }

    /* =========================
       ACTUALIZAR
       ========================= */
    @PostMapping("/update")
    public String updateMedico(@Valid @ModelAttribute("medico") MedicoUpdateDTO medicoDTO,
                                BindingResult result,
                                RedirectAttributes redirectAttributes,
                                Locale locale) {

        logger.info("Actualizando técnico con ID {}", medicoDTO.getId());

        if (result.hasErrors()) {
            return "views/medico/medico-form";
        }

        try {
            medicoService.update(medicoDTO);
            return "redirect:/medicos";

        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage(
                    "msg.medico-controller.detail.notFound",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos";

        } catch (Exception e) {
            logger.error("Error al actualizar técnico {}: {}", medicoDTO.getId(), e.getMessage(), e);
            String msg = messageSource.getMessage(
                    "msg.medico-controller.update.error",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos/edit?id=" + medicoDTO.getId();
        }
    }

    /* =========================
       ELIMINAR
       ========================= */
    @PostMapping("/delete")
    public String deleteMedico(@RequestParam("id") Long id,
                                RedirectAttributes redirectAttributes,
                                Locale locale) {

        logger.info("Eliminando técnico con ID {}", id);

        try {
            medicoService.delete(id);
            return "redirect:/medicos";

        } catch (ResourceNotFoundException ex) {
            String msg = messageSource.getMessage(
                    "msg.medico-controller.detail.notFound",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos";

        } catch (Exception e) {
            logger.error("Error al eliminar técnico {}: {}", id, e.getMessage(), e);
            String msg = messageSource.getMessage(
                    "msg.medico-controller.delete.error",
                    null,
                    locale
            );
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/medicos";
        }
    }
}
