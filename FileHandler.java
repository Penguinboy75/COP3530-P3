import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
/**
 * FileHandler class, reads/writes from/to the input/output files
 */
public class FileHandler {

    private static int skippedCount = 0;
    /**
     * @return skippedCount
     */
    public static int getSkippedCount() {
        return skippedCount;
    }
    /**
     * Helper function to clean the line
     * @param line
     * @return line(post modified)
     */
    private static String cleanLine(String line) {
        return line.replace("\uFEFF", "").trim();
    }
    
    private static Member findMember(ArrayList<Member> members, String memberId) {
        for (Member m : members) {
            if (m.getMemberID().equals(memberId)) {
                return m;
            }
        }
        return null;
    }

    // Read members.csv and return the list of members.
    //   - Create an ArrayList<Member>.
    //   - Open the file with a Scanner inside try/catch (FileNotFoundException).
    //     If the file is missing, print a clear message.
    //   - For each line:
    //        * clean it with cleanLine() (optional) and skip it if it is empty 
    //        * split on ","  (and trim each piece)
    //        * 4 fields -> new Member(first, last, email, id)
    //        * 5 fields -> new PremiumMember(first, last, email, id, subscription)
    //        * anything else -> print a message and skip the line
    //   Remember the file order is: id,first,last,email[,subscription]
    
    /**
     * Takes in a file's name,
     * opens the file,
     * reads the file line by line,
     * trims it,
     * and then based on the number of lines given; determine the membership type and add that specific type of member
     * @param fileName
     * @return the list of members
     */
    public static ArrayList<Member> readMemberData(String fileName) {
        ArrayList<Member> members = new ArrayList<>();
        try {
        	File file = new File(fileName);
        	Scanner sc = new Scanner(file);
        	while (sc.hasNext()) { // iterate through each line
            	String line = sc.nextLine();
        		line = cleanLine(line);
        		String[] lines = line.split(",");
        		for (String s : lines) {
        			s = s.trim();
        		}
        		if (lines.length == 4) { // regular member
        			String first = lines[1];
        			String last = lines[2];
        			String email = lines[3];
        			String id = lines[0];
        			members.add(new Member(first,last,email,id));
        		}
        		else if (lines.length == 5) { // PremiumMember
        			String first = lines[1];
        			String last = lines[2];
        			String email = lines[3];
        			String id = lines[0];
        			String subscription = lines[4];
        			members.add(new PremiumMember(first,last,email,id,subscription));
        		}
        		else {
        			System.out.printf("Incorrect number of fields, skipping item");
        			continue;
        		}
            }
        	sc.close();
        } catch (FileNotFoundException e) {
        	System.out.printf("%s", e.getMessage());
        }
        return members;
    }

    // TODO 2: Read requests.csv and build the list of Checkout objects.
    //   - Reset skippedCount to 0 at the start.
    //   - Same file-reading pattern as above.
    //   - For each line, SKIP it (print a message, skippedCount++) if:
    //        a) it does not have exactly 5 fields
    //        b) the date is not valid.  Hint:
    //              try { LocalDate.parse(dateText); }
    //              catch (DateTimeParseException e) { ...skip... }
    //        c) findMember(members, memberId) returns null
    //   - Otherwise create a Book from fields 1-3, then a Checkout
    //     from the found member, the book, and the date (field 4).
    //   File order: memberId,bookId,title,author,requestDate
    /**
     * Takes in a file's name, and a list of members,
     * parses all the data,
     * skips anything that isn't correct,
     * compiles all the checkouts needed,
     * and then returns the list of checkouts
     * @param fileName
     * @return the list of members
     */
    public static ArrayList<Checkout> readRequestData(String fileName, ArrayList<Member> members) {
        ArrayList<Checkout> checkouts = new ArrayList<>();
        skippedCount = 0;
        File file = new File(fileName);
        try {
	        Scanner sc = new Scanner(file);
	        while (sc.hasNextLine()) {
	        	// SKIP Conditions:
	        	// (A) not exactly 5 fields
	        	// lines.length != 5
	        	// (B) Unparseable date
	        	// (C) Findmembers returns null
	        	String line = sc.nextLine();
	        	String[] lines = line.split(",");   
	        	if (lines.length != 5) {
	        		System.out.printf("Invalid number of fields: Skipping line\n");
	        		skippedCount++;
	        		continue;
	        	}
	        	String dateText = lines[4];
	        	try {
					LocalDate.parse(dateText);
	        	} catch (DateTimeParseException e) {
	        		System.out.printf("Unparseable date exception: Skipping line\n");
	        		skippedCount++;
	        		continue;
	        	}
	        	String memberID = lines[0];
	        	Member member = findMember(members, memberID);
	        	if (member == null) {
	        		System.out.printf("null member: Skipping line\n");
	        		skippedCount++;
	        		continue;
	        	}
	        	String bookID = lines[1];
	        	String title = lines[2];
	        	String author = lines[3];
	        	Book book = new Book(bookID,title,author);
	        	
	        	//  Create a Book from fields 1-3, then a Checkout
	            //  from the found member, the book, and the date (field 4).
	        	checkouts.add(new Checkout(member,book,dateText));
	        }
	        sc.close();
        } catch (FileNotFoundException e) {
        	System.out.printf("%s\n",e.getMessage());
        }
        return checkouts;
    }
    // TODO 3: Write every checkout to the output file.
    //   - Use a PrintWriter inside try/catch.
    //   - For each Checkout, write ONE line: checkout.getFileData()
    /**
     * Writes all of the checkout data to the output file
     * @param fileName
     * @param checkouts
     */
    public static void writeData(String fileName, ArrayList<Checkout> checkouts) {
    	try {
			PrintWriter pw = new PrintWriter(fileName);
			for (Checkout c : checkouts) {
	    		pw.println(c.getFileData());
	    	}
			pw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
    	
    }
}