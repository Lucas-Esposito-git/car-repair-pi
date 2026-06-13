package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.ServicoExternoDTO;
import com.mycompany.car.repair.pi.entity.ServicoExternoEntity;
import com.mycompany.car.repair.pi.mapper.ServicoExternoMapper;
import com.mycompany.car.repair.pi.service.ServicoExternoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/servicos-externos")
public class ServicoExternoController extends GenericController<ServicoExternoEntity, ServicoExternoDTO, ServicoExternoService, ServicoExternoMapper> {}
