import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class PersonDAO {
    private static final int BATCH_SIZE = 5000;

    public static void insertPersons(List<Person> persons, Connection conn) throws SQLException {
        String sql = "INSERT INTO Person(firstname, lastname, dob, email) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int count = 0;
            for (Person p : persons) {
                ps.setString(1, p.getFirstName());
                ps.setString(2, p.getLastName());
                ps.setDate(3, p.getDob());
                ps.setString(4, p.getEmail());
                ps.addBatch();

                count++;
                if (count % BATCH_SIZE == 0) {
                    ps.executeBatch();
                    conn.commit();
                    ps.clearBatch();
                }
            }
            ps.executeBatch();
            conn.commit();
        }
    }
}
