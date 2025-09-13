import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IdSuchen {

    public static long search(long id, String tabellenname) {
        String sql = "SELECT id FROM" + tabellenname.toLowerCase() + "WHERE id=?";

        try (Connection conn = DB.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                id = rs.getLong("id");
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return id;
    }
}