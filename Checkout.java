import java.time.LocalDate;
/**
 * Class that handles the checkout process
 * holds the member, the book, and the checkoutdate
 */
public class Checkout implements Printable{
	private Member member;
	private Book book;
	private String checkoutDate; // format: yyyy-MM-dd
	
	Checkout(Member member, Book book, String checkoutDate){
		this.member = member;
		this.book = book;
		this.checkoutDate = checkoutDate;
	}
	/**
	 * getDueDate doesn't have any parameters because it works solely off of local variables and methods
	 * basically it will take in the number of days the member is allotted (which changes based on their subscription type)
	 * then it adds that to their checkout date; and returns their due date.
	 * @return dueDate
	 */
	String getDueDate() {
		// must return checkout date + the member's loan period
		int days = member.getLoanPeriodDays();
		return LocalDate.parse(checkoutDate).plusDays(days).toString();
	}
	/**
	 * getFileData returns the information in a csv friendly format:
	 * "memberData,bookData,checkoutDate,dueDate"
	 * these will be in the formats listed from their respective classes
	 */
	@Override
	public String getFileData() {
		return member.getFileData() + "," + book.getFileData() + "," + this.getCheckoutDate() + "," + getDueDate();
	}

	// getters and setters
	public Member getMember() {
		return member;
	}

	public void setMember(Member member) {
		this.member = member;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public String getCheckoutDate() {
		return checkoutDate;
	}

	public void setCheckoutDate(String checkoutDate) {
		this.checkoutDate = checkoutDate;
	}
}
