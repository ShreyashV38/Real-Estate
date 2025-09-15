public class Apartment extends ResidentialBuilding implements Rentable, Sellable {

	double monthlyRent;
    double sellingPrice;
    double commissionRate;

    public Apartment(String location, double AreaInSqFt, double price, int totalFloors, int TotalApt, 
                     double monthlyRent, double sellingPrice, double commissionRate) {
        super(location, AreaInSqFt, price, totalFloors, TotalApt);
        this.monthlyRent = monthlyRent;
        this.sellingPrice = sellingPrice;
        this.commissionRate = commissionRate;
    }

    
    public void display() { 
        super.display();
        System.out.println("Monthly Rent: " + monthlyRent + ", Selling Price: " + sellingPrice);
    }

    
    public double calculateRent(int months) {
        return monthlyRent * months;
    }

    
    public double calculateCommission() { 
        return commissionRate * sellingPrice;
    }
}