
package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JacobPG
 */
public interface DAOTrasaccional {

    boolean create(Object obj) throws SQLException;
    Object get(Object key) throws SQLException;
    List getAll() throws SQLException;
    boolean update(Object obj);
    boolean delete(Object obj);
    
}
