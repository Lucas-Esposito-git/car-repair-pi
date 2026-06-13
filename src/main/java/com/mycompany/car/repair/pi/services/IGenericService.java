/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.car.repair.pi.services;


import com.mycompany.car.repair.pi.domains.BaseModel;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 *
 * @author lucas-lgeo
 */
public interface IGenericService<
        E extends BaseModel,
        R extends IGenericRepository<E>,
        V extends IGenericValidation<E, R>> {

    E findByIdActive(Long id);

    Page<E> findAllActive(Pageable pageable);

    E insert(E entity);

    E update(E entity);

    void delete(Long id);
}
