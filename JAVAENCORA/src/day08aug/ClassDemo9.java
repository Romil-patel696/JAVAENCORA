package day08aug;
public class ClassDemo9 {
	public static void main(String[] args) {
		PaintBrush brush=new PaintBrush();
		brush.paint=new RedPaintt();//dependency injection
		brush.doPaint();
	}
}
class PaintBrush{
	Paintt paint;
	public void doPaint() {
		paint.color();
	}
}


abstract class Paintt{
	public abstract void color();
}
class RedPaintt extends Paintt{
	@Override
	public void color() {
		System.out.println("red color....");
	}
}
class BluePaintt extends Paintt{
	@Override
	public void color() {
		System.out.println("blue color...");
	}
}
class GreenPaintt extends Paintt{
	@Override
	public void color() {
		System.out.println("green color...");
	}
}