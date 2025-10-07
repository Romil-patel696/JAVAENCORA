package day28aug;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;

public class BankingSys {
    public static void main(String[] args) {
        Connection con = ConnectionUtility.getConnection();
        Savepoint sp = null;
        String senderAcc = "123456789123";
        String receiverAcc = "123456789124";
        Float transferAmount = 10000F;
        try {
            sp = con.setSavepoint("beforeTransfer");

            PreparedStatement ps1 = con.prepareStatement("SELECT amount FROM users WHERE accountNo=?");
            ps1.setString(1, senderAcc);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                throw new Exception("sender account not found");
            }
            float senderBalance=rs.getFloat(1);
            if (senderBalance<transferAmount) {
                throw new Exception("low balance!");
            }
            
            //debit
            PreparedStatement ps2=con.prepareStatement("UPDATE Users SET amount=amount-? WHERE accountNo=?");
            ps2.setFloat(1, transferAmount);
            ps2.setString(2, senderAcc);
            ps2.executeUpdate();
            
            
            	//add
            PreparedStatement ps3 = con.prepareStatement("UPDATE Users SET amount=amount+? WHERE accountNo=?");
            ps3.setFloat(1, transferAmount);
            ps3.setString(2, receiverAcc);
            int rows=ps3.executeUpdate();
            if (rows==0) {
                throw new Exception("receiver account not found");
            }
            
//            insert
            PreparedStatement ps4 = con.prepareStatement("INSERT INTO Logs(details) VALUES(?)");
            ps4.setString(1, "transfered "+transferAmount+"from Acc No." +senderAcc +"to Acc No." +receiverAcc);
            ps4.executeUpdate();

           //commit
            ConnectionUtility.closeConnection(null, null);
            System.out.println("transaction successful");

        }catch(Exception e) {
            e.printStackTrace();
            try {
                ConnectionUtility.closeConnection(e, sp);
            }catch(Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("transaction rolled back");
        }
    }
}

//notes : create a object of table and do all ops in it .. DAO data access object , DTO data transfer object data table object ,.. 
// craeet a a interface  intrtface employee_DAO , haev multiple method like " Employee findByPryKey(eId)",Collection  findAll()  return a collection of details .., void save(DTO),  void delete(DTO), void Update(DTO);;      
