
import de.huxhorn.sulky.ulid.ULID;
import java.util.ArrayList;
import java.util.List;

public class IdComparisonDemo {

    // Simulating auto-increment IDs (like in a DB)
    private static long autoIncrementId = 0;

    public static long getAutoIncrementId() {
        return ++autoIncrementId; // increment and return
    }

    // ULID generator
    private static final ULID ulid = new ULID();

    public static String getUlid() {
        return ulid.nextULID();
    }

    // Extract timestamp from ULID (first 48 bits)
    public static long getTimestampFromUlid(String ulidStr) {
        return ULID.parseULID(ulidStr).timestamp();
    }

    public static void main(String[] args) throws InterruptedException {
        List<Long> autoIds = new ArrayList<>();
        List<String> ulids = new ArrayList<>();

        // Store generation times for comparison
        List<Long> autoTimes = new ArrayList<>();
        List<Long> ulidTimes = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            long autoStart = System.currentTimeMillis();
            autoIds.add(getAutoIncrementId());
            autoTimes.add(System.currentTimeMillis() - autoStart);

            Thread.sleep(5); // tiny delay to visualize ULID time differences

            long ulidStart = System.currentTimeMillis();
            String generatedUlid = getUlid();
            ulids.add(generatedUlid);
            ulidTimes.add(System.currentTimeMillis() - ulidStart);
        }

        // Print results
        System.out.println("=== Auto-Increment IDs ===");
        for (int i = 0; i < autoIds.size(); i++) {
            System.out.println("ID: " + autoIds.get(i) +
                    " | Generation Time: " + autoTimes.get(i) + " ms");
        }

        System.out.println("\n=== ULIDs ===");
        for (int i = 0; i < ulids.size(); i++) {
            long ulidTimestamp = getTimestampFromUlid(ulids.get(i));
            System.out.println("ID: " + ulids.get(i) +
                    " | Time Diff from Prev: " +
                    (i == 0 ? "N/A" : (ulidTimestamp - getTimestampFromUlid(ulids.get(i - 1))) + " ms"));
        }
    }
}