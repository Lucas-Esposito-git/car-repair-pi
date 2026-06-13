package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.ServicoInternoDTO;
import com.mycompany.car.repair.pi.dto.AdicionarFuncionarioServicoDTO;
import com.mycompany.car.repair.pi.entity.ServicoInternoEntity;
import com.mycompany.car.repair.pi.mapper.ServicoInternoMapper;
import com.mycompany.car.repair.pi.service.ServicoInternoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/servicos-internos")
public class ServicoInternoController extends GenericController<ServicoInternoEntity, ServicoInternoDTO, ServicoInternoService, ServicoInternoMapper> {
    @PostMapping("/{id}/funcionarios")
    public ResponseEntity<ServicoInternoDTO> adicionarFuncionario(@PathVariable Long id, @RequestBody AdicionarFuncionarioServicoDTO dto) {
        return ResponseEntity.ok(mapper.toDto(service.adicionarFuncionario(id, dto.getFuncionarioId())));
    }
}
