/**
 * Class Member contains all the same information as class Member, as well as their subscription type
 */
public class PremiumMember extends Member {
	private String subscriptionType;
	public PremiumMember(String firstName, String lastName, String email, String memberID, String subscriptionType) {
		super(firstName, lastName, email, memberID);
		this.subscriptionType = subscriptionType;
	}
	
	@Override
	int getLoanPeriodDays() {
		return 28;
	}
	/**
	 * getFileData overrides the method from Member, and gives the data
	 * in the format "memberID,firstName,lastName,subscriptionType"
	 * this uses the "super" identifier in order to show that it's using the previous class's method as well
	 */
	@Override
	public String getFileData() {
		return super.getFileData() + "," + this.getSubscriptionType();
	}
	
	// getters and setters
	public String getSubscriptionType() {
		return subscriptionType;
	}
	public void setSubscriptionType(String subscriptionType) {
		this.subscriptionType = subscriptionType;
	}
}