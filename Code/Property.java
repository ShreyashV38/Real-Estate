
public class Property {
	String Location;
	double AreaInSqFt;
	double price;
	
	Property(){}
	Property(String Location ,double AreaInSqFt,double price){
		this.Location=Location;
		this.AreaInSqFt=AreaInSqFt;
		this.price=price;
		}
	void display() {
		System.out.println("Property INFO..");
		System.out.println(Location+"\t"+AreaInSqFt+"\t"+price+"\t");
	}
	
}
