/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.sql.SQLException;
import repository.db.DBBroker;

/**
 *
 * @author anastankovic
 */
public abstract class AbstractSO {
    
    protected static DBBroker dbbr = new DBBroker();
    
    public void execute(Object param) throws Exception {
        try {
            precondition(param);
            startTransaction();
            executeOperation(param);
            comitTransaction();
            System.out.println("Uspesno izvrsena operacija!!!");
        } catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Greska kod cuvanja!!!");
            rollbackTransaction();
            throw exception;
        }finally{
            disconnect();
        }
        
    }

    protected abstract void precondition(Object param)throws Exception;

    protected abstract void executeOperation(Object param) throws Exception;

    private void startTransaction() throws SQLException, Exception {
        dbbr.connect();
    }

    protected void comitTransaction() throws Exception{
         dbbr.commit();
    }

    protected void rollbackTransaction() throws Exception {
        dbbr.rollback();
    }

    private void disconnect() throws SQLException {
        dbbr.disconnect();
    }

    
}
