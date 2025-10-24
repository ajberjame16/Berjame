// 30. GymMembership and PremiumMembership

class GymMembership {
    String memberName, type;
    int duration;
    public GymMembership(String memberName, String type, int duration) {
        this.memberName = memberName; this.type = type; this.duration = duration;
    }
    public double calculateFees() { return duration * 1000; }
    public boolean checkSpecialOffers() { return "Premium".equals(type); }
}
class PremiumMembership extends GymMembership {
    boolean trainer, spa;
    public PremiumMembership(String memberName, String type, int duration, boolean trainer, boolean spa) {
        super(memberName, type, duration); this.trainer = trainer; this.spa = spa;
    }
}

public class GymMembershipMain {
    public static void main(String[] args) {
        PremiumMembership pm = new PremiumMembership("Alice", "Premium", 12, true, true);
        System.out.println("Membership fee: " + pm.calculateFees());
        System.out.println("Special offers? " + pm.checkSpecialOffers());
    }
}
