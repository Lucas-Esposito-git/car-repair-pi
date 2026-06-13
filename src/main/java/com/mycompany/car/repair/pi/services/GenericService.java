package com.mycompany.car.repair.pi.services;

import com.mycompany.car.repair.pi.domains.BaseModel;
import com.mycompany.car.repair.pi.exceptions.ResourceNotFoundException;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public abstract class GenericService<E extends BaseModel, R extends IGenericRepository<E>, V extends IGenericValidation<E, R>>
        implements IGenericService<E, R, V> {

    @Autowired
    protected R repository;

    @Autowired(required = false)
    protected V validation;

    @Override
    public E findByIdActive(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro não encontrado com ID: " + id));
    }

    @Override
    public Page<E> findAllActive(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public E insert(E entity) {
        if (validation != null) {
            validation.validateFieldsInsert(entity);
            validation.validateInsert(entity);
        }
        return repository.save(entity);
    }

    @Override
    public E update(E entity) {
        if (validation != null) {
            validation.validateFieldsUpdate(entity);
            validation.validateUpdate(entity);
        }
        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        if (validation != null) {
            validation.validateDelete(id);
        }
        E entity = findByIdActive(id);
        repository.delete(entity);
    }
}
