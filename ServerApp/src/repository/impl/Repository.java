/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.impl;

import domain.GenericEntity;
import java.util.List;

/**
 *
 * @author anastankovic
 */
public interface Repository {
    
    List<GenericEntity> getAll(GenericEntity entity) throws Exception;

    void add(GenericEntity entity) throws Exception;

    void edit(GenericEntity entity) throws Exception;

    void delete(GenericEntity entity) throws Exception;

    GenericEntity addWithReturn(GenericEntity entity) throws Exception;

    List<GenericEntity> getByQuery(GenericEntity entity, String query) throws Exception;
    
}
