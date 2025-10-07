package day28aug;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collection;

public class BankingSys2 {
    public static void main(String[] args) {
    	Savepoint sp = null;
        String senderAcc = "564578348715";
        String receiverAcc = "345647847638";
        Float transferAmount = 4000F;
        try {
        	Users_DAO obj=new Users_DAO();
        	obj.connBuild();
//        	sp = obj.con.setSavepoint("beforeTransfer");
        	
        	//sender
        	User_DTO objSender=obj.findByPrimarykey(senderAcc);
            if (objSender==null) {
                throw new Exception("sender account not found");
            }
            float senderBalance=objSender.getAmount();
            if (senderBalance<transferAmount) {
                throw new Exception("low balance!");
            }
            //debit
            User_DTO senderObjUpdat=new User_DTO();
            senderObjUpdat.setAccountNo(senderAcc);
            senderObjUpdat.setAmount(objSender.getAmount()-transferAmount);
            senderObjUpdat.setName(objSender.getName());
            obj.update(senderObjUpdat); 
            
           // reciver
        	User_DTO objReciver=obj.findByPrimarykey(receiverAcc);
        	 if (objReciver==null) {
                 throw new Exception("receiver account not found");
             }
        	 //credit
        	 User_DTO objReciverUpdate=new User_DTO();
        	 objReciverUpdate.setAccountNo(objReciver.getAccountNo());
        	 objReciverUpdate.setAmount(objReciver.getAmount()+transferAmount);
        	 objReciverUpdate.setName(objReciver.getName());
             obj.update(objReciverUpdate);
             
             //close user connection
             obj.dissconection();
             System.out.println("transaction successful");

             LogDetails.buildLoggesConnection();
             DTO_Logger logObjUpdate= new DTO_Logger(343, senderAcc, "debideted amount "+transferAmount+ " from "+senderAcc+ " and credited to " + receiverAcc +" on "+LocalDate.now()+" at "+LocalDateTime.now());
             LogDetails.LogDetail(logObjUpdate);
             DTO_Logger logObjUpdate2= new DTO_Logger(343, receiverAcc, "credited amount "+transferAmount+ " to "+receiverAcc+ " and debited from " +senderAcc  + " on "+LocalDate.now()+" at "+LocalDateTime.now());
             LogDetails.LogDetail(logObjUpdate2);
//             for(DTO_Logger d : LogDetails.logACC(receiverAcc)) {
//            	 System.out.println( d.toString());
//             }
             LogDetails.closeLoggerConnectio();
             
             
             
             
        }catch(Exception e) {
            e.printStackTrace();
            try {
            	DTO_Logger logObjUpdate= new DTO_Logger(343, senderAcc, "transaction FAILED due to some error involve accounts are : "+receiverAcc+ " and "+senderAcc+" on "+LocalDate.now()+" at "+LocalTime.now());
            	LogDetails.LogDetail(logObjUpdate);
            	DTO_Logger logObjUpdate2= new DTO_Logger(343, receiverAcc, "transaction FAILED due to some error involve accounts are : "+ receiverAcc+ " and "+senderAcc+" on "+LocalDate.now()+" at "+LocalTime.now());
            	LogDetails.LogDetail(logObjUpdate2);
                ConnectionUtility.closeConnection(e, sp);
            }catch(Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("transaction rolled back");
        }
        finally {
			
		}
    }
}