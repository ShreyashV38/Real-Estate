
public class Land extends Property{
	boolean isArgricultural;
	
	Land(){}
	Land(String Location ,double AreaInSqFt,double price,boolean isAgricultural){
		super(Location,AreaInSqFt,price);
		this.isArgricultural=isArgricultural;
	}
	void display() {
		super.display();
		System.out.print(isArgricultural);
	}
}
