package day08aug;

import java.util.Scanner;
public class ClassDemo91 {
	public static void main(String[] args) {
		Fan shaitan=new Fan();
		while(true) {
			//Scanner scan=new Scanner(System.in);
			//System.out.println("Press a key and press enter...");
			//scan.next();
			shaitan.pull();
		}
		//Fan khaitan=new Fan();
	}
}
class Fan{
	int i=0;
	public void pull() {
		if(i==0) {
			i=1;
			System.out.println("switch on state....");
		}
		else if(i==1) {
			i=2;
			System.out.println("medium speed state....");
		}
		else if(i==2) {
			i=3;
			System.out.println("high speed state....");
		}
		else if(i==3) {
			i=0;
			System.out.println("switch off state.....");
		}
	}
}
