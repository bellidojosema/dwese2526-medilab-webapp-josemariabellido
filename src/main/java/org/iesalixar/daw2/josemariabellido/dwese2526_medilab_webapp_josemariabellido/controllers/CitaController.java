package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.controllers;

import jakarta.validation.Valid;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos.CitaDAO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.daos.MedicoDAO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers.CitaMapper;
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
@RequestMapping("/citas")
public class CitaController {

    private static final Logger logger = LoggerFactory.getLogger(CitaController.class);

    @Autowired
    private CitaDAO citaDAO;

    @Autowired
    private MedicoDAO medicoDAO;

    @Autowired
    private MessageSource messageSource;

    // --------------------- Listado ---------------------
    @GetMapping
    public String listCitas(@RequestParam(name = "page", defaultValue = "0") int page,
                            @RequestParam(name = "size", defaultValue = "10") int size,
                            @RequestParam(name = "sortField", defaultValue = "fechaHora") String sortField,
                            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                            Model model) {

        logger.info("Listando citas page={}, size={}, sortField={}, sortDir={}", page, size, sortField, sortDir);

        if (page < 0) page = 0;
        if (size <= 0) size = 10;

        try {
            long totalElements = citaDAO.countCitas();
            int totalPages = (int) Math.ceil((double) totalElements / size);
            if (totalPages > 0 && page >= totalPages) page = totalPages - 1;

            List<Cita> citas = citaDAO.listCitasPage(page, size, sortField, sortDir);
            List<CitaDTO> citasDTO = CitaMapper.toDTOList(citas);

            model.addAttribute("listCitas", citasDTO);
            model.addAttribute("currentPage", page);
            model.addAttribute("pageSize", size);
            model.addAttribute("totalPages", totalPages);
            model.addAttribute("totalElements", totalElements);
            model.addAttribute("sortField", sortField);
            model.addAttribute("sortDir", sortDir);
            model.addAttribute("reverseSortDir", "asc".equalsIgnoreCase(sortDir) ? "desc" : "asc");

        } catch (Exception e) {
            logger.error("Error al listar las citas: {}", e.getMessage());
            model.addAttribute("errorMessage", "Error al listar las citas.");
        }

        return "views/cita/cita-list";
    }

    // --------------------- Formulario creación ---------------------
    @GetMapping("/new")
    public String showNewForm(Model model) {
        logger.info("Mostrando formulario para nueva cita.");

        model.addAttribute("cita", new CitaCreateDTO());
        model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
        model.addAttribute("isEdit", false);

        return "views/cita/cita-form";
    }


    @PostMapping("/insert")
    public String insertCita(@Valid @ModelAttribute("cita") CitaCreateDTO citaDTO,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Insertando nueva cita con código {}", citaDTO.getCodigo());

        try {
            if (result.hasErrors()) {
                model.addAttribute("cita", citaDTO);
                model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
                return "views/cita/cita-form";
            }

            // Validar código duplicado
            if (citaDAO.existsCitaByCodigo(citaDTO.getCodigo())) {
                String errorMessage = messageSource.getMessage("msg.cita-controller.insert.codigoExist", null, locale);
                model.addAttribute("errorMessage", errorMessage);
                model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
                return "views/cita/cita-form";
            }

            Medico medico = medicoDAO.getMedicoById(citaDTO.getMedicoId());
            if (medico == null) {
                String errorMessage = messageSource.getMessage("msg.cita-controller.insert.medicoNotFound", null, locale);
                model.addAttribute("errorMessage", errorMessage);
                model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
                return "views/cita/cita-form";
            }

            Cita cita = CitaMapper.toEntity(citaDTO, medico);
            citaDAO.insertCita(cita);

        } catch (Exception e) {
            logger.error("Error al insertar cita: {}", e.getMessage());
            String errorMessage = messageSource.getMessage("msg.cita-controller.insert.error", null, locale);
            model.addAttribute("errorMessage", errorMessage);
            model.addAttribute("cita", citaDTO);
            model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
            return "views/cita/cita-form";
        }

        return "redirect:/citas";
    }

    // --------------------- Formulario edición ---------------------
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id, Model model) {
        logger.info("Mostrando formulario de edición para cita con ID {}", id);

        Cita cita = citaDAO.getCitaById(id);
        if (cita == null) {
            return "redirect:/citas";
        }

        CitaUpdateDTO citaDTO = CitaMapper.toUpdateDTO(cita);

        model.addAttribute("cita", citaDTO);
        model.addAttribute("listMedicos", medicoDAO.listAllMedicos());
        model.addAttribute("isEdit", true);

        return "views/cita/cita-form";
    }

    @PostMapping("/update")
    public String updateCita(@Valid @ModelAttribute("cita") CitaUpdateDTO citaDTO,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Actualizando cita con ID {}", citaDTO.getIdCita());

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Formulario incorrecto");
            return "redirect:/citas/edit?id=" + citaDTO.getIdCita();
        }

        try {
            if (result.hasErrors()) return "views/cita/cita-form";

            if (citaDAO.existsCitaByCodigoAndNotId(citaDTO.getCodigo(), citaDTO.getIdCita())) {
                String errorMessage = messageSource.getMessage("msg.cita-controller.update.codigoExist", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
                return "redirect:/citas/edit?id=" + citaDTO.getIdCita();
            }

            Cita cita = citaDAO.getCitaById(citaDTO.getIdCita());
            if (cita == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "No se encontró la cita.");
                return "redirect:/citas";
            }

            Medico medico = null;

            if (citaDTO.getMedicoId() != null) {
                medico = medicoDAO.getMedicoById(citaDTO.getMedicoId());
                if (medico == null) {
                    redirectAttributes.addFlashAttribute("errorMessage", "No se encontró el médico asociado.");
                    return "redirect:/citas";
                }
            }


            CitaMapper.copyToExistingEntity(citaDTO, cita, medico);
            citaDAO.updateCita(cita);

        } catch (Exception e) {
            logger.error("Error al actualizar cita con ID {}: {}", citaDTO.getIdCita(), e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Error al actualizar la cita.");
        }

        return "redirect:/citas";
    }

    // --------------------- Eliminación ---------------------
    @PostMapping("/delete")
    public String deleteCita(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        logger.info("Eliminando cita con ID {}", id);
        citaDAO.deleteCita(id);
        return "redirect:/citas";
    }

    // --------------------- Detalle ---------------------
    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Mostrando detalle de la cita con ID {}", id);

        try {
            Cita cita = citaDAO.getCitaById(id);
            if (cita == null) {
                String msg = messageSource.getMessage("msg.cita-controller.detail.notFound", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", msg);
                return "redirect:/citas";
            }

            CitaDetailDTO citaDTO = CitaMapper.toDetailDTO(cita);
            model.addAttribute("cita", citaDTO);
            return "views/cita/cita-detail";

        } catch (Exception e) {
            logger.error("Error al obtener detalle de la cita {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Error al obtener detalle de la cita.");
            return "redirect:/citas";
        }
    }
}
