package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.VeiculoDTO;
import com.mycompany.car.repair.pi.entity.VeiculoEntity;
import com.mycompany.car.repair.pi.mapper.VeiculoMapper;
import com.mycompany.car.repair.pi.service.VeiculoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController extends GenericController<VeiculoEntity, VeiculoDTO, VeiculoService, VeiculoMapper> {}
