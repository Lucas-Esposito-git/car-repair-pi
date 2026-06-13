package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.PrestadorDTO;
import com.mycompany.car.repair.pi.entity.PrestadorEntity;
import com.mycompany.car.repair.pi.mapper.PrestadorMapper;
import com.mycompany.car.repair.pi.service.PrestadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prestadores")
public class PrestadorController extends GenericController<PrestadorEntity, PrestadorDTO, PrestadorService, PrestadorMapper> {}
