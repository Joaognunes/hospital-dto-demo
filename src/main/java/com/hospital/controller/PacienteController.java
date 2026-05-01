package com.hospital.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.hospital.dto.PacienteDTO;
import com.hospital.service.PacienteService;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<PacienteDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public PacienteDTO salvar(@RequestBody PacienteDTO dto) {
        return service.salvar(dto);
    }
}
