import java.util.ArrayList;
public class Animal {
	private String name;
	private int gender;
	
	public Animal(String name,int gender) {
		this.name=name;
		this.gender=gender;
	}
	
	public String getName() {
		return this.name;
	}
	public int getGender() {
		return this.gender;
	}
	public void breath() {
		System.out.println(this.getName() + " is breathing.");
	}
}
