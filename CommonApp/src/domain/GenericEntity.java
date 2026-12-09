/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author anastankovic
 */
public interface GenericEntity {
    
    String getTableName();
    
    String getInsertValues();
    
    String getAttributesForInsert();
    
    void setID(Long id);
    
    String getWhereCondition();
    
    String getAttributesForUpdate();
    
    String getJoinCondition();
    
    String getWhereConditionForDelete();
    
    List<GenericEntity> getResultSet(ResultSet rs) throws SQLException;
    
    
    
}
