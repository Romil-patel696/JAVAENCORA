package day28aug;

import java.sql.SQLException;
import java.util.Collection;

public interface DAO_Loggers {
	public DTO_Logger findByPrimarykey(String SNo) throws SQLException;
	public Collection<DTO_Logger> findByAccountNo(String accNo) throws SQLException;
	public Collection<DTO_Logger> findAll() throws SQLException;
	public void save(DTO_Logger obj) throws SQLException, Exception;
}
