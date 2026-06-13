package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.PecaDTO;
import com.mycompany.car.repair.pi.entity.PecaEntity;
import com.mycompany.car.repair.pi.mapper.PecaMapper;
import com.mycompany.car.repair.pi.service.PecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pecas")
public class PecaController extends GenericController<PecaEntity, PecaDTO, PecaService, PecaMapper> {}
