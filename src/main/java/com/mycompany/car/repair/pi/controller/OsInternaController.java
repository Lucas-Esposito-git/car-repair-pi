package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.OsInternaDTO;
import com.mycompany.car.repair.pi.dto.AdicionarPecaDTO;
import com.mycompany.car.repair.pi.dto.AdicionarServicoInternoDTO;
import com.mycompany.car.repair.pi.entity.OsInternaEntity;
import com.mycompany.car.repair.pi.mapper.OsInternaMapper;
import com.mycompany.car.repair.pi.service.OsInternaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/os-internas")
public class OsInternaController extends GenericController<OsInternaEntity, OsInternaDTO, OsInternaService, OsInternaMapper> {
    @PostMapping("/{id}/servicos")
    public ResponseEntity<OsInternaDTO> adicionarServico(@PathVariable Long id, @RequestBody AdicionarServicoInternoDTO dto) {
        return ResponseEntity.ok(mapper.toDto(service.adicionarServico(id, dto.getServicoInternoId(), dto.getQuantidade())));
    }

    @PostMapping("/{id}/pecas")
    public ResponseEntity<OsInternaDTO> adicionarPeca(@PathVariable Long id, @RequestBody AdicionarPecaDTO dto) {
        return ResponseEntity.ok(mapper.toDto(service.adicionarPeca(id, dto.getPecaId(), dto.getQuantidade())));
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<OsInternaDTO> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toDto(service.finalizar(id)));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<OsInternaDTO> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toDto(service.cancelar(id)));
    }
}
