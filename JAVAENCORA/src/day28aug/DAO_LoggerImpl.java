package day28aug;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

public class DAO_LoggerImpl implements DAO_Loggers{
	Connection con;
	
	public DAO_LoggerImpl() {
		// TODO Auto-generated constructor stub
	}
	
	public  DAO_LoggerImpl(Connection con) {
		this.con=con;
		// TODO Auto-generated constructor stub
	}
	
	public void connBuild() throws Exception{
		con=ConnectionUtility.getConnection();
	}
	public void dissconection() throws Exception{
		ConnectionUtility.closeConnection(null, null);
	}
	
	@Override
	public Collection<DTO_Logger> findAll() throws SQLException {
	Statement s= con.createStatement();
	ResultSet res=s.executeQuery("select * from LogsUser;");
	Collection<DTO_Logger> col=new ArrayList<>();
	while(res.next()) {
		DTO_Logger obj=new DTO_Logger();
		obj.setAccountNo(res.getString(2));
		obj.setSNo(res.getInt(1));
		obj.setDetails(res.getString(3));
		col.add(obj);	
	}
	return col;
	}
	
	@Override
	public Collection<DTO_Logger> findByAccountNo(String accNo) throws SQLException {
		PreparedStatement pstm=con.prepareStatement("select * from LogsUser where accountNo=?;");
		pstm.setString(1, accNo);
		ResultSet resAcc=pstm.executeQuery();
		Collection<DTO_Logger> col=new ArrayList<>();
		while(resAcc.next()) {
			DTO_Logger obj=new DTO_Logger();
			obj.setAccountNo(resAcc.getString(2));
			obj.setSNo(resAcc.getInt(1));
			obj.setDetails(resAcc.getString(3));
			col.add(obj);	
		}
		return col;
	}
	
	@Override
	public DTO_Logger findByPrimarykey(String SNo) throws SQLException{
		PreparedStatement p=con.prepareStatement("select * from LogsUser where SNo=?");
		p.setString(1, SNo);
		ResultSet res=p.executeQuery();
		DTO_Logger obj=new DTO_Logger();
		if(res.next()) {
			obj.setAccountNo(res.getString(2));
			obj.setSNo(res.getInt(1));
			obj.setDetails(res.getString(3));
		}
		return obj;
	
	}

		@Override
		public void save(DTO_Logger obj) throws SQLException, Exception {
			PreparedStatement stmt=con.prepareStatement("Insert into LogsUser(accountNo, details) values(?, ?)");
//			stmt.setInt(1, obj.getSNo());
			stmt.setString(1, obj.getAccountNo());
			stmt.setString(2, obj.getDetails());
			int res=stmt.executeUpdate();
			System.out.println("total rows affected after save "+res);
			
		}

}
