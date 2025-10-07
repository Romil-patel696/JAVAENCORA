package day28aug;

import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.Collection;

interface DataAccessObjectInterface{
	public User_DTO findByPrimarykey(String accountNo) throws SQLException;
	public Collection<User_DTO> findAll() throws SQLException;
	public void save(User_DTO obj) throws SQLException, Exception;
	public void update(User_DTO obj) throws SQLException;
	public void delete(User_DTO obj) throws SQLException;
}