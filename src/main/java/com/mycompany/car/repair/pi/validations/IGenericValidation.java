/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.car.repair.pi.validations;

import com.mycompany.car.repair.pi.domains.BaseModel;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;


/**
 *
 * @author lucas-lgeo
 */
public interface IGenericValidation<
        E extends BaseModel,
        R extends IGenericRepository<E>> {

    void validateFields(E entity);

    default void validateFieldsInsert(E entity) {
    }

    default void validateFieldsUpdate(E entity) {
    }

    default void validateInsert(E entity) {
    }

    default void validateUpdate(E entity) {
    }

    default void validateDelete(Long id) {
    }
}
