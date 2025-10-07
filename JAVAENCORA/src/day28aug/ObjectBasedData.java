package day28aug;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;

public class ObjectBasedData {
   public static void main(String[] args) throws Exception{
	   Users_DAO obj=new Users_DAO();
	   obj.connBuild();
	   
	   User_DTO dtoObj=new User_DTO();
	   Collection<User_DTO> col= obj.findAll();
	   for(User_DTO o : col) {
		   System.out.println(o.toString());
		   
	   }
//	   dtoObj= obj.findByPrimarykey("123456789123");
//	   System.out.println(dtoObj);
	   
//	   obj.delete(dtoObj);
//	   for(User_DTO o : obj.findAll()) {
//		   System.out.println(o.toString());  
//	   }
	   
	   User_DTO neObj= new User_DTO("jhgff", "123456789675", 85000);
	   
	   obj.save(neObj);
	   for(User_DTO o : obj.findAll()) {
		   System.out.println(o.toString());  
	   }
	  obj.dissconection();
	
	   
	}
}
