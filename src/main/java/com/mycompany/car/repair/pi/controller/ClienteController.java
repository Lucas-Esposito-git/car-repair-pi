package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.ClienteDTO;
import com.mycompany.car.repair.pi.entity.ClienteEntity;
import com.mycompany.car.repair.pi.mapper.ClienteMapper;
import com.mycompany.car.repair.pi.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController extends GenericController<ClienteEntity, ClienteDTO, ClienteService, ClienteMapper> {}
