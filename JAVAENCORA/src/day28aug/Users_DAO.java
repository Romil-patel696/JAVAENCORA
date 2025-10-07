package day28aug;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

public class Users_DAO implements DataAccessObjectInterface{
		Connection con;
		
		public Users_DAO() {
			// TODO Auto-generated constructor stub
		}
		public Users_DAO(Connection con) {
			this.con=con;
			// TODO Auto-generated constructor stub
		}
		
		public void connBuild() throws Exception{
			con=ConnectionUtility.getConnection();
		}
		public void dissconection() throws Exception{
			ConnectionUtility.closeConnection(null, null);
		}
		

		public Collection<User_DTO>  findAll() throws SQLException{
						Statement s= con.createStatement();
						ResultSet res=s.executeQuery("Select * from users");
						Collection<User_DTO> col=new ArrayList<>();
						while(res.next()) {
							User_DTO obj=new User_DTO();
							obj.setAccountNo(res.getString(2));
							obj.setName(res.getString(1));
							obj.setAmount(res.getFloat(3));
							col.add(obj);	
						}
						return col;
						
			}
	
		public User_DTO findByPrimarykey(String accountNo) throws SQLException{
			PreparedStatement p=con.prepareStatement("select * from users where accountNo=?");
			p.setString(1, accountNo);
			ResultSet res=p.executeQuery();
			User_DTO obj=new User_DTO();
			if(res.next()) {
				obj.setAccountNo(res.getString(2));
				obj.setName(res.getString(1));
				obj.setAmount(res.getFloat(3));
			}
			return obj;
		}
		
		@Override
		public void delete(User_DTO obj) throws SQLException {
			PreparedStatement p=con.prepareStatement("DELETE from users where accountNo=?");
			p.setString(1, obj.getAccountNo());
			int res=p.executeUpdate();
			System.out.println("total rows affected after deleting  "+res);
			
			
		}
		
		@Override
		public void save(User_DTO obj) throws SQLException{
		PreparedStatement stmt=con.prepareStatement("Insert into users values(?, ?, ?)");
		stmt.setString(1, obj.getName());
		stmt.setString(2, obj.getAccountNo());
		stmt.setFloat(3, obj.getAmount());
		int res=stmt.executeUpdate();
		System.out.println("total rows affected after save "+res);
		}
		
		@Override
		public void update(User_DTO obj) throws SQLException {
			PreparedStatement stmt=con.prepareStatement("Update users set name=?, amount=? where accountNo=?");
			stmt.setString(1, obj.getName());
			stmt.setFloat(2, obj.getAmount());
			stmt.setString(3, obj.getAccountNo());
			int res=stmt.executeUpdate();
			System.out.println("total rows affected after update "+res);
		}
		
		
}

