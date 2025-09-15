import java.util.Scanner;
public class RealEstateDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int flag=1;
		while(flag==1){
			System.out.println();
			System.out.println("\nPress 1 for Single Inheritence\nPress 2 for Multilevel Inheritence\nPress 3 for Hierachical Inheritence\n"
					+ "Press 4 for Muiltiple & Hybrid Inheritence\nPress any other button to exit");
			int input=sc.nextInt();
			switch(input) {
			case 1:
				Building b1=new Building("Panjim",1500,15000000,20);
				b1.display();
				break;
			
			case 2:
				ResidentialBuilding r1=new ResidentialBuilding("Arambol",1000,1000000,10,50);
				r1.display();
				break;
			
			case 3:
				Building b2=new Building("Mapusa",100,1000000,5);
				Land l1=new Land("Mapusa",200,5000000,true);
				b2.display();
				l1.display();
				break;
				
			case 4:
				Apartment a1=new Apartment("Margao",500,17900000,20,100,60000,100000000,10);
				a1.calculateCommission();
				a1.calculateRent(12);
				a1.display();
				break;
			
			default:
				System.out.println("Exiting.......");
				flag=0;
				break;
			}
			
		}
		sc.close();
	}

}
