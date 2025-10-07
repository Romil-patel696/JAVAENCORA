//package day25Aug;
//import java.io.*;
//
////Step 1: Make your class Serializable
//class Student implements Serializable {
//
// private int rollNo;
// private String name;
//
// public Student(int rollNo, String name) {
//     this.rollNo = rollNo;
//     this.name = name;
// }
//
// public String toString() {
//     return "Student[rollNo=" + rollNo + ", name=" + name + "]";
// }
//}
//
//public class SerilizableRough {
// public static void main(String[] args) {
//     Student s1 = new Student(101, "Romil");
//
//     try {
//         // Step 2: Create FileOutputStream
//        FileOutputStream fos=new FileOutputStream("myFielObject.ser");
//        
//        ObjectOutputStream oos= new ObjectOutputStream(fos);
//        oos.writeObject(s1);
//
//         oos.close();
//         fos.close();
//         System.out.println("✅ Object has been serialized and saved to student.ser");
//
//     } catch (Exception e) {
//         e.printStackTrace();
//     }
// }
//}
