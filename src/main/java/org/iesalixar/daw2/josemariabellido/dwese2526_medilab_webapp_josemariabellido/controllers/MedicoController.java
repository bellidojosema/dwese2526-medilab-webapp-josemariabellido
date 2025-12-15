package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.controllers;


import jakarta.validation.Valid;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos.MedicoDAO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers.MedicoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private static final Logger logger = LoggerFactory.getLogger(MedicoController.class);

    @Autowired
    private MedicoDAO medicoDAO;

    @Autowired
    private MessageSource messageSource;

    // --------------------- Listado ---------------------
    @GetMapping
    public String listMedicos(@RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "size", defaultValue = "10") int size,
                              @RequestParam(name = "sortField", defaultValue = "nombre") String sortField,
                              @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                              Model model) {

        logger.info("Listando médicos page={}, size={}, sortField={}, sortDir={}", page, size, sortField, sortDir);

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        try {
            long totalElements = medicoDAO.countMedicos();
            int totalPages = (int) Math.ceil((double) totalElements / size);
            if (totalPages > 0 && page >= totalPages) page = totalPages - 1;

            List<Medico> medicos = medicoDAO.listMedicosPage(page, size, sortField, sortDir);
            List<MedicoDTO> medicosDTO = MedicoMapper.toDTOList(medicos);

            model.addAttribute("listMedicos", medicosDTO);
            model.addAttribute("currentPage", page);
            model.addAttribute("pageSize", size);
            model.addAttribute("totalPages", totalPages);
            model.addAttribute("totalElements", totalElements);
            model.addAttribute("sortField", sortField);
            model.addAttribute("sortDir", sortDir);
            model.addAttribute("reverseSortDir", "asc".equalsIgnoreCase(sortDir) ? "desc" : "asc");

        } catch (Exception e) {
            logger.error("Error al listar los médicos: {}", e.getMessage());
            model.addAttribute("errorMessage", "Error al listar los médicos.");
        }

        return "views/medico/medico-list";
    }

    // --------------------- Formulario creación ---------------------
    @GetMapping("/new")
    public String showNewForm(Model model) {
        logger.info("Mostrando formulario para nuevo médico.");
        model.addAttribute("medico", new MedicoCreateDTO());
        return "views/medico/medico-form";
    }

    @PostMapping("/insert")
    public String insertMedico(@Valid @ModelAttribute("medico") MedicoCreateDTO medicoDTO,
                               BindingResult result,
                               Model model, // agregamos Model
                               RedirectAttributes redirectAttributes,
                               Locale locale) {

        logger.info("Insertando nuevo médico con email {}", medicoDTO.getEmail());

        try {
            // Si hay errores de validación, devolvemos el form con el modelo
            if (result.hasErrors()) {
                model.addAttribute("medico", medicoDTO); // muy importante
                return "views/medico/medico-form";
            }

            // Validar email duplicado
            if (medicoDAO.existsMedicoByEmail(medicoDTO.getEmail())) {
                String errorMessage = messageSource.getMessage("msg.medico-controller.insert.emailExist", null, locale);
                model.addAttribute("errorMessage", errorMessage);
                model.addAttribute("medico", medicoDTO);
                return "views/medico/medico-form";
            }

            // Validar DNI duplicado
            if (medicoDAO.existsMedicoByDni(medicoDTO.getDni())) {
                String errorMessage = messageSource.getMessage("msg.medico-controller.insert.dniExist", null, locale);
                model.addAttribute("errorMessage", errorMessage);
                model.addAttribute("medico", medicoDTO);
                return "views/medico/medico-form";
            }

            // Mapper DTO -> Entity
            Medico medico = MedicoMapper.toEntity(medicoDTO);
            medicoDAO.insertMedico(medico);
            logger.info("Médico insertado correctamente con ID {}", medico.getIdUsuario());

        } catch (Exception e) {
            logger.error("Error al insertar médico: {}", e.getMessage());
            String errorMessage = messageSource.getMessage("msg.medico-controller.insert.error", null, locale);
            model.addAttribute("errorMessage", errorMessage);
            model.addAttribute("medico", medicoDTO);
            return "views/medico/medico-form";
        }

        // Redirigir a la lista si todo va bien
        return "redirect:/medicos";
    }

    // --------------------- Formulario edición ---------------------
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id, Model model) {
        logger.info("Mostrando formulario de edición para médico con ID {}", id);
        try {
            Medico medico = medicoDAO.getMedicoById(id);
            if (medico == null) {
                model.addAttribute("errorMessage", "No se encontró el médico.");
                return "redirect:/medicos";
            }
            MedicoUpdateDTO medicoDTO = MedicoMapper.toUpdateDTO(medico);
            model.addAttribute("medico", medicoDTO);
        } catch (Exception e) {
            logger.error("Error al obtener médico con ID {}: {}", id, e.getMessage());
            model.addAttribute("errorMessage", "Error al obtener el médico.");
        }
        return "views/medico/medico-form";
    }

    @PostMapping("/update")
    public String updateMedico(@Valid @ModelAttribute("medico") MedicoUpdateDTO medicoDTO,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Locale locale) {

        logger.info("Actualizando médico con ID {}", medicoDTO.getIdUsuario());

        try {
            if (result.hasErrors()) return "views/medico/medico-form";

            if (medicoDAO.existsMedicoByEmailAndNotId(medicoDTO.getEmail(), medicoDTO.getIdUsuario())) {
                String errorMessage = messageSource.getMessage("msg.medico-controller.update.emailExist", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
                return "redirect:/medicos/edit?id=" + medicoDTO.getIdUsuario();
            }

            Medico medico = medicoDAO.getMedicoById(medicoDTO.getIdUsuario());
            if (medico == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "No se encontró el médico.");
                return "redirect:/medicos";
            }

            MedicoMapper.copyToExistingEntity(medicoDTO, medico);
            medicoDAO.updateMedico(medico);

        } catch (Exception e) {
            logger.error("Error al actualizar médico con ID {}: {}", medicoDTO.getIdUsuario(), e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Error al actualizar el médico.");
        }

        return "redirect:/medicos";
    }

    // --------------------- Eliminación ---------------------
    @PostMapping("/delete")
    public String deleteMedico(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        logger.info("Eliminando médico con ID {}", id);
        medicoDAO.deleteMedico(id);
        return "redirect:/medicos";
    }

    // --------------------- Detalle ---------------------
    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Mostrando detalle del médico con ID {}", id);

        try {
            Medico medico = medicoDAO.getMedicoById(id);
            if (medico == null) {
                String msg = messageSource.getMessage("msg.medico-controller.detail.notFound", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", msg);
                return "redirect:/medicos";
            }

            MedicoDetailDTO medicoDTO = MedicoMapper.toDetailDTO(medico);
            model.addAttribute("medico", medicoDTO);
            return "views/medico/medico-detail";

        } catch (Exception e) {
            logger.error("Error al obtener detalle del médico {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Error al obtener detalle del médico.");
            return "redirect:/medicos";
        }
    }
}

