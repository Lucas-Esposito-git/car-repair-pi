package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.FuncionarioDTO;
import com.mycompany.car.repair.pi.entity.FuncionarioEntity;
import com.mycompany.car.repair.pi.mapper.FuncionarioMapper;
import com.mycompany.car.repair.pi.service.FuncionarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController extends GenericController<FuncionarioEntity, FuncionarioDTO, FuncionarioService, FuncionarioMapper> {}
