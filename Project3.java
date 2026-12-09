import java.util.ArrayList;

/**
 * Main class to take in both files; and process everything
 * @author Sean Wilford
 * @version 1.0.0
 */
public class Project3 {
    // File names. Use these fields; do not type file names anywhere else.
    public static String memberFileName  = "members.csv";
    public static String requestFileName = "requests.csv";
    public static String reportFileName  = "checkout_report.csv";
    // Data lists
    public static ArrayList<Member> memberList = new ArrayList<>();
    public static ArrayList<Checkout> checkoutList = new ArrayList<>();

    /**
     * main function
     * @param args (unused)
     */
    public static void main(String[] args) {
        // TODO 1: Read the members into memberList.
    	memberList = FileHandler.readMemberData(memberFileName);
        // TODO 2: Read the requests into checkoutList (pass in memberList).
    	checkoutList = FileHandler.readRequestData(requestFileName,memberList);
        // TODO 3: Write checkoutList to the report file.
    	FileHandler.writeData(reportFileName, checkoutList);
        // TODO 4: Print this summary:
    	System.out.printf("Members loaded: %d\n", memberList.size());
    	System.out.printf("Requests Processed: %d\n", checkoutList.size());
    	System.out.printf("Requests skipped: %d\n", FileHandler.getSkippedCount());

    }
}