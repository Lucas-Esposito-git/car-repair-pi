/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.car.repair.pi.helpers;

import java.util.List;
import org.springframework.data.domain.Page;

/**
 *
 * @author lucas-lgeo
 */
public interface IGenericMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);

    List<D> toDtoList(List<E> entities);

    default Page<D> toDtoPage(Page<E> entities) {
        return entities.map(this::toDto);
    }
}
