package com.mycompany.car.repair.pi.controller;

import com.mycompany.car.repair.pi.controllers.GenericController;
import com.mycompany.car.repair.pi.dto.FornecedorDTO;
import com.mycompany.car.repair.pi.entity.FornecedorEntity;
import com.mycompany.car.repair.pi.mapper.FornecedorMapper;
import com.mycompany.car.repair.pi.service.FornecedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController extends GenericController<FornecedorEntity, FornecedorDTO, FornecedorService, FornecedorMapper> {}
