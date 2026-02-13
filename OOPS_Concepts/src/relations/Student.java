package relations;

public class Student extends Person{
	int sno;
	String course;
	double fee;
	
	//USES-A relations (behavioral relationship b/w bike and student obj)
	void goingToCollegeBy(Bike b) {
		System.out.println(this.name + " is going to college by " + b.bikeName + " bike");
	}
}
