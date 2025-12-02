package SpringProject;

public class Alien {
	
	private int age;
	private Laptop lap;
	private Desktop desktop;
	private int salary=2100000;
	
	public Alien() {
		System.out.println("Object Created");
	}
	public Alien(int salary){
		this.salary=salary;
		System.out.println("ParameterConstructor called");
		System.out.println(salary);
	}
	
	// public Alien(int age, Laptop lap){
	// 	this.age=age;
	// 	this.lap=lap;
	// 	System.out.println(age);
	// 	lap.laptop1();
	// }  
	public int getAge() {
		return age;
	}
	public void setAge(int age) {    // Setter Injection
		System.out.println("Setter called");
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	
	public void setSalary(int salary) {    // Setter Injection
		this.salary = salary;
	}
	
	public Laptop getLap() {
		return lap;
	}
	
	public void setLap(Laptop lap) {
		this.lap = lap;
	}
	public Desktop getDesktop(){
		return  desktop;
	}
	public void  setDesktop(Desktop desktop){
		this.desktop=desktop;
	}
	public void code() {
		System.out.println("Coding");
		System.out.println(salary);
		lap.laptop1();
		desktop.Desktop1();
	}
	
}