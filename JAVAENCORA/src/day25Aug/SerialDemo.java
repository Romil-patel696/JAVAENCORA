package day25Aug;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerialDemo {
	public static void main(String[] args) throws Exception{
		Student ramu2024=new Student("ramu",560);
		System.out.println(ramu2024);
		FileOutputStream fos=new FileOutputStream("marks.dat");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(ramu2024);
		System.out.println("he re writes the exam again for improvement");
		ramu2024.marks=450;
		System.out.println(ramu2024);
		
		System.out.println("jhi boomba...go back to old time....");
		
		FileInputStream fis=new FileInputStream("marks.dat");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student ramu2025=(Student)ois.readObject();
		System.out.println(ramu2024);
		System.out.println(ramu2025);
	}
}

class Student implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String name;
	int marks;
	public Student(String name,int marks) {
		this.name=name;
		this.marks=marks;
	}
	@Override
	public String toString() {
		return this.name+":"+this.marks;
	}
}