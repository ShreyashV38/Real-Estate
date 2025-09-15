
public class Building extends Property{
	int totalFloors;
	//Building(){}
	Building(String Location ,double AreaInSqFt,double price,int totalFloors){
		super(Location,AreaInSqFt,price);
		this.totalFloors=totalFloors;
	}
	void display() {
		super.display();
		System.out.print(totalFloors+"\t");
	}
}
