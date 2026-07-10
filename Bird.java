public class Bird extends Animal{
	private Boolean flyable;
	public Bird(String name, int gender, Boolean flyable) {
		super(name,gender);
		this.flyable=flyable;
	}
	public Boolean getFlyable() {
		return this.flyable;
	}
	public void fly() {
		if(flyable) {
		System.out.println(this.getName()+ " is flying~");
		}else{
			System.out.println(this.getName()+ " can't fly QQ");
		}
	}
	public void breath() {
		System.out.println("Birdie "+this.getName()+ " is breathing.");
	}

}
