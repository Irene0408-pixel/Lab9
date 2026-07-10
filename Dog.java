public class Dog extends Animal {
	private String breed;
	public Dog(String name, int gender, String breed) {
		super(name,gender);
		this.breed=breed;
	}
	public String getBreed() {
		return this.breed;
	}
	public void bark() {
		System.out.println(this.getName()+ " barks");
	}
	public void run() {
		System.out.println(this.getName()+ " is running");
	}

}
