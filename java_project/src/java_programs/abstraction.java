package java_programs;


abstract class shape{
	abstract void draw();
}
class Rectangle extends shape{
	void draw() {
		System.out.println("draw rectangle");}
	
	}
class Circle extends shape{
	void draw() {
		System.out.println("draw circle");}
	
	}


public class abstraction {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
shape s=new Circle();
s.draw();
	}

}
