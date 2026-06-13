package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.OsExternaDTO;
import com.mycompany.car.repair.pi.dto.AdicionarServicoExternoDTO;
import com.mycompany.car.repair.pi.entity.OsExternaEntity;
import com.mycompany.car.repair.pi.mapper.OsExternaMapper;
import com.mycompany.car.repair.pi.service.OsExternaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/os-externas")
public class OsExternaController extends GenericController<OsExternaEntity, OsExternaDTO, OsExternaService, OsExternaMapper> {
    @PostMapping("/{id}/servicos")
    public ResponseEntity<OsExternaDTO> adicionarServico(@PathVariable Long id, @RequestBody AdicionarServicoExternoDTO dto) {
        return ResponseEntity.ok(mapper.toDto(service.adicionarServico(id, dto.getServicoExternoId(), dto.getQuantidade())));
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<OsExternaDTO> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toDto(service.finalizar(id)));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<OsExternaDTO> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toDto(service.cancelar(id)));
    }
}
