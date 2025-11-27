import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int TOTAL_RECORDS = 10_000_000;
    private static final int GENERATE_BATCH = 10000;

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            int inserted = 0;
            while (inserted < TOTAL_RECORDS) {
                int toGenerate = Math.min(GENERATE_BATCH, TOTAL_RECORDS - inserted);
                List<Person> batch = new ArrayList<>(toGenerate);

                // Generate Person objects
                for (int i = 0; i < toGenerate; i++) {
                    batch.add(PersonGenerator.generatePerson());
                }

                // Insert batch into database
                PersonDAO.insertPersons(batch, conn);
                inserted += toGenerate;
                System.out.println(inserted + " records inserted...");
            }

            long end = System.currentTimeMillis();
            System.out.println("All " + TOTAL_RECORDS + " records inserted in " + ((end-start)/1000) + " seconds.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
