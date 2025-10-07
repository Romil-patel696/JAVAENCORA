package day28aug;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;

public class LogDetails {
	public static DAO_LoggerImpl logObj=new  DAO_LoggerImpl();
	public static void buildLoggesConnection() throws SQLException {		
		try {
			logObj.connBuild();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void LogDetail(DTO_Logger obj) throws Exception {       
		logObj.save(obj);
	}
	 public static Collection<DTO_Logger>  logACC(String acc) throws SQLException{
     	return logObj.findByAccountNo(acc);
     }
	 public static void closeLoggerConnectio() throws SQLException {
		 try {
			logObj.dissconection();
		 } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }	 
	 }	 
}
