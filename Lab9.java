import java.util.ArrayList;
public class Lab9 {
public static void main(String[] args) {
	 //a
	 Dog dogA = new Dog("Ruka",0,"Shiba");
	 Dog dogB = new Dog("Maya",1,"Samoyed");
	 Dog dogC = new Dog("Lucy",1,"Husky");
	 Bird birdA = new Bird("Kiwi",0,false);
	 Bird birdB = new Bird("Chuchu",1,false);
	 Bird birdC = new Bird("Dove",1,true);
	 //b
	 ArrayList<Dog> dogs = new ArrayList<>();
	 dogs.add(dogA);
	 dogs.add(dogB);
	 dogs.add(dogC);
	 ArrayList<Bird> birds = new ArrayList<>();
	 birds.add(birdA);
	 birds.add(birdB);
	 birds.add(birdC);
	 //c
	 System.out.println("Doggies names:");
	 for (Dog d : dogs) {
		    System.out.print(d.getName()+" ");
		}
	 System.out.println("\nBirdies names:");
	 for (Bird b : birds) {
		    System.out.print(b.getName()+" ");
		}
	 //d
	 System.out.println("\n\nComparison of dogA & birdA's breathe result:");
	 dogA.breath();
	 birdA.breath();
	 
	// e.
	 System.out.println("\nMake all the dogs run and bark:");
	 for(Dog d:dogs) {
		 d.run();
		 d.bark();
		 }
	// f.
	 System.out.println("\nMake all the bird fly:");
	 for(Bird b:birds) {
		 b.fly();
		 }
	// g.
	 System.out.println("\nAll the dog breeds:");
	 for(Dog d:dogs) {
		 System.out.print(d.getBreed()+" ");
		 }
	// h.
	 System.out.println("\nAll the unflyable birds:");
	 for (Bird b : birds) {
		    if (!b.getFlyable()) {    
		        System.out.print(b.getName()+" ");
		    }
	 }
}
}