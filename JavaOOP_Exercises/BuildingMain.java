// 25. Building, ResidentialBuilding, CommercialBuilding

class Building {
    String address;
    int floors;
    double area;
    public Building(String address, int floors, double area) {
        this.address = address; this.floors = floors; this.area = area;
    }
}
class ResidentialBuilding extends Building {
    int apartments;
    double rentPerUnit;
    public ResidentialBuilding(String address, int floors, double area, int apartments, double rentPerUnit) {
        super(address, floors, area); this.apartments = apartments; this.rentPerUnit = rentPerUnit;
    }
    public double calculateRent() { return apartments * rentPerUnit; }
}
class CommercialBuilding extends Building {
    double officeSpace;
    double rentPerSqM;
    public CommercialBuilding(String address, int floors, double area, double officeSpace, double rentPerSqM) {
        super(address, floors, area); this.officeSpace = officeSpace; this.rentPerSqM = rentPerSqM;
    }
    public double calculateRent() { return officeSpace * rentPerSqM; }
}

public class BuildingMain {
    public static void main(String[] args) {
        ResidentialBuilding rb = new ResidentialBuilding("123 Elm", 5, 400, 10, 10000);
        CommercialBuilding cb = new CommercialBuilding("456 Oak", 10, 900, 500, 50);
        System.out.println("Residential rent: " + rb.calculateRent());
        System.out.println("Commercial rent: " + cb.calculateRent());
    }
}
