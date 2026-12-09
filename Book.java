/**
 * Class that defines a book
 * it holds the book's ID, title, and author
 */
public class Book implements Printable{
	private String bookID;
	private String title;
	private String author;
	
	Book(String bookID, String title, String author){
		this.bookID = bookID;
		this.title = title;
		this.author = author;
	}
	
	/**
	 * getFileData returns the information from the Book in a csv friendly format
	 * "bookID,title,author"
	 */
	@Override
	public String getFileData() {
		return this.getBookID() + "," + this.getTitle() + "," + this.getAuthor();
	}
	// getters and setters
	
	public String getBookID() {
		return bookID;
	}

	public void setBookID(String bookID) {
		this.bookID = bookID;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}	
}