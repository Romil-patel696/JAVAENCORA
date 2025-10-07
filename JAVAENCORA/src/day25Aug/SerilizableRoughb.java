package day25Aug;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;

public class SerilizableRoughb {
public static void main(String []args) throws IOException, ClassNotFoundException{
	FileInputStream fis=new FileInputStream("myFielObject.ser");
	ObjectInputStream ois=new ObjectInputStream(fis);
	
	Student s2=(Student) ois.readObject();
	
	
	
	ois.close();
	fis.close();
	System.out.println(s2);
	
}
}
