
public class ResidentialBuilding extends Building{
	int TotalApt;
	ResidentialBuilding(String Location ,double AreaInSqFt,double price,int totalFloors,int TotalApt){
		super(Location,AreaInSqFt,price,totalFloors);
		this.TotalApt=TotalApt;
	}
	void display() {
		super.display();
		System.out.print(TotalApt+"\t");
	}
}
