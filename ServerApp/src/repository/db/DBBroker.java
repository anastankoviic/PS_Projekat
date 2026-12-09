/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;

import domain.GenericEntity;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;
import repository.impl.Repository;
/**
 *
 * @author anastankovic
 */
public class DBBroker implements Repository {
    
    private Connection connection;
    
    public void connect() throws Exception{
        
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream("config/dbconfig.properties"));
            
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");
            
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            System.out.println("Konekcija sa bazom podataka uspesno uspostavljena!");
            
            
            
        }catch (SQLException ex) {
            System.out.println("Greska! Konekcija sa bazom nije uspesno uspostavljena!\n" + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }catch (Exception ex) {
            System.out.println("Greska pri povezivanju sa bazom!\n" + ex.getMessage());
            ex.printStackTrace();
            throw ex; 
        }
         
        
    }
    
    public void disconnect() throws SQLException {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Konekcija sa bazom uspesno raskinuta!");
            }
        } catch (SQLException ex) {
            System.out.println("Greska! Konekcija sa bazom nije uspesno raskinuta!\n" + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }
    }
    

    public void commit() throws SQLException {
        try {
            
            if(connection!=null && !connection.isClosed()){
                connection.commit();
                System.out.println("Transakcija uspesno potvrdjena!");
            }
            
        } catch (SQLException ex) {
            System.out.println("Transakcija nije potvrdjena!\n" + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }
    }

    public void rollback() throws SQLException {
        try {
            
            if(connection!=null && !connection.isClosed()){
                connection.rollback();
                System.out.println("Transakcija uspesno ponistena!");
            }
            
        } catch (SQLException ex) {
            System.out.println("Transakcija nije ponistena!\n" + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }
    }

    @Override
    public List<GenericEntity> getAll(GenericEntity entity) throws Exception {
        
        String upit = "SELECT * FROM " + entity.getTableName();
        if (entity.getJoinCondition() != null && !entity.getJoinCondition().isEmpty()) {
            upit += " " + entity.getJoinCondition();
        }
        System.out.println("Izvrsava se upit: " + upit);
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(upit);
        
        List<GenericEntity> lista = entity.getResultSet(rs); 
        rs.close();
        st.close();
        return lista;
    }

    @Override
    public void add(GenericEntity entity) throws Exception {
         String upit = "INSERT INTO " + entity.getTableName() + 
                      " (" + entity.getAttributesForInsert() + ") VALUES (" + entity.getInsertValues() + ")";
        System.out.println("Izvrsava se upit: " + upit);
       
        Statement st = connection.createStatement();
        st.executeUpdate(upit, Statement.RETURN_GENERATED_KEYS);
        
        ResultSet rs = st.getGeneratedKeys();
        if (rs.next()) {
            entity.setID(rs.getLong(1));
        }
        
        rs.close();
        st.close();
    }

    @Override
    public void edit(GenericEntity entity) throws Exception {
        String upit = "UPDATE " + entity.getTableName() + 
                      " SET " + entity.getAttributesForUpdate() + 
                      " WHERE " + entity.getWhereCondition();
        System.out.println("Izvrsava se upit: " + upit);
        Statement st = connection.createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void delete(GenericEntity entity) throws Exception {
        String upit = "DELETE FROM " + entity.getTableName() + 
                      " WHERE " + entity.getWhereConditionForDelete();
        System.out.println("Izvrsava se upit: " + upit);
        Statement st = connection.createStatement();
        st.executeUpdate(upit);
        st.close();
    }
    

    @Override
    public GenericEntity addWithReturn(GenericEntity entity) throws Exception {
        String upit = "INSERT INTO " + entity.getTableName() + 
                      " (" + entity.getAttributesForInsert() + ") VALUES (" + entity.getInsertValues() + ")";
        System.out.println("Izvrsava se upit: " + upit);
        
        PreparedStatement ps = connection.prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);
        ps.executeUpdate();
        
        ResultSet tableKeys = ps.getGeneratedKeys();
        if (tableKeys.next()) {
            Long id = tableKeys.getLong(1);
            entity.setID(id); 
        }
        tableKeys.close();
        ps.close();
        return entity;
    }

    @Override
    public List<GenericEntity> getByQuery(GenericEntity entity, String query) throws Exception {
        String upit = "SELECT * FROM " + entity.getTableName();
        if (entity.getJoinCondition() != null && !entity.getJoinCondition().isEmpty()) {
            upit += " " + entity.getJoinCondition();
        }
        if (query != null && !query.isEmpty()) {
            upit += " WHERE " + query;
        }
        System.out.println("Izvrsava se upit: " + upit);
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(upit);
        
        List<GenericEntity> lista = entity.getResultSet(rs);
        rs.close();
        st.close();
        return lista;
    }
    
}
