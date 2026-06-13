/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.car.repair.pi.controllers;

import com.mycompany.car.repair.pi.domains.BaseModel;
import com.mycompany.car.repair.pi.dtos.BaseDTO;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import com.mycompany.car.repair.pi.services.IGenericService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author lucas-lgeo
 */
public abstract class GenericController<
        E extends BaseModel,
        D extends BaseDTO,
        S extends IGenericService<E, ?, ?>,
        M extends IGenericMapper<E, D>> {

    @Autowired
    protected S service;

    @Autowired
    protected M mapper;

    @GetMapping("/{id}")
    public ResponseEntity<D> findById(@PathVariable Long id) {
        E entity = service.findByIdActive(id);
        D dto = mapper.toDto(entity);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<Page<D>> findAll(Pageable pageable) {
        Page<E> entities = service.findAllActive(pageable);
        Page<D> dtos = mapper.toDtoPage(entities);
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<D> insert(@RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        E saved = service.insert(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<D> update(@PathVariable Long id, @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        entity.setId(id);

        E updated = service.update(entity);

        return ResponseEntity.ok(mapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Registro removido com sucesso.");
    }
}
