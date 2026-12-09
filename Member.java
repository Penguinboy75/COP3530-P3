/**
 * Class Member contains all the same information as class Person, as well as their memberID
 */
public class Member extends Person{
	private String memberID;
	public Member(String firstName, String lastName, String email, String memberID) {
		super(firstName, lastName, email);
		this.memberID = memberID;
	}
	
	int getLoanPeriodDays() {
		return 14;
	}
	
	/**
	 * getFileData overrides the method from Person, and gives the data
	 * in the format "memberID,firstName,lastName"
	 * this uses the "super" identifier in order to show that it's using the previous class's method as well
	 */
	@Override
	public String getFileData() {
		return this.getMemberID() + "," + super.getFileData();
	}
	
	// getters and setters
	public String getMemberID() {
		return memberID;
	}

	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
}