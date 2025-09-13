// DAS THROWS WARNT EINFACH NUR DAS EINE NULLPOINTER-/ SQLEXCEPTION GEWORFEN WERDEN KANN
// DABEI WIRD DIE VERARNTWORTUNG DER AUSNAHME BEHANDLUNG AUF DEN AUFRUFER GESCHOBEN

// stmt.setLong() muss vor einem ResultSet Aufruf declariert werden!

// throws NullPointerException, SQLException
// DAS MUSS MIR NOCH EINMAL ERKLÄRT WERDEN

import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.Connection;


public class Mitarbeiter {
    private long id;
    private long person_id;
    private long bildungstraeger_id;

    public Mitarbeiter (long person_id, long bildungstraeger_id) {
        this.id = 0;
        this.person_id = person_id;
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public Mitarbeiter (long id, long person_id, long bildungstraeger_id) {
        this.id = id;
        this.person_id = person_id;
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPerson_id() {
        return person_id;
    }

    public void setPerson_id(long person_id) {
        this.person_id = person_id;
    }

    public long getBildungstraeger_id() {
        return bildungstraeger_id;
    }

    public void setBildungstraeger_id(long bildungstraeger_id) {
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS mitarbeiter" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "person_id INT," +
                "bildungstraeger_id INT," +
                "FOREIGN KEY (person_id) REFERENCES person(id)," +
                "FOREIGN KEY (bildungstraeger_id) REFERENCES bildungstraeger(id))";

        try (Connection conn = DB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

    }

    public void save() {
        ArrayList<Mitarbeiter> content = new ArrayList<>();

        String sql1 = "SELECT person_id, bildungstraeger_id FROM mitarbeiter WHERE person_id=? AND bildungstraeger_id=?";
        String sql2 = "INSERT INTO mitarbeiter (person_id,bildungstraeger_id) VALUES (?,?)";

        boolean person_exists = false;
        boolean bild_exists = false;

        // ES WIRD ÜBERPRÜFT OB ES DEN EINTRAG IN DER TABELLE SCHON GIBT
        try (Connection conn = DB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql1)) {

            stmt.setLong(1, this.getPerson_id());
            stmt.setLong(2, this.getBildungstraeger_id());

            ResultSet rs1 = stmt.executeQuery();

            if (rs1.next()) {
                content.add(new Mitarbeiter(rs1.getLong("person_id"), rs1.getLong("bildungstraeger_id")));
            }

            for (Mitarbeiter mitarbeiter : content) {

                if (mitarbeiter.getPerson_id() == this.getPerson_id()) {
                    person_exists = true;
                }

                if (mitarbeiter.getBildungstraeger_id() == this.getBildungstraeger_id()) {
                    bild_exists = true;
                }
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        try (Connection conn = DB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS)) {

            if (!person_exists | !bild_exists) {
                stmt.setLong(1, this.getPerson_id());
                stmt.setLong(2, this.getBildungstraeger_id());
                stmt.executeUpdate();

                ResultSet rs3 = stmt.getGeneratedKeys();

                if (rs3.next()) {
                    this.setId(rs3.getLong("id"));
                }
            }
        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }
    }


    @Override
    public String toString() {
        return "id: " + id + ", person_id: " + person_id + ", bildungstraeger_id: " + bildungstraeger_id;
    }

    public static ArrayList<Mitarbeiter> loadAll() {
        ArrayList<Mitarbeiter> mitarbeiter = new ArrayList<>();
            String sql = "SELECT * FROM mitarbeiter";

            try (Connection conn = DB.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    mitarbeiter.add(new Mitarbeiter(rs.getLong("id"), rs.getLong("person_id"), rs.getLong("bildungstraeger_id")));
                }

            } catch (NullPointerException | SQLException e) {
                e.fillInStackTrace();
            }

        return mitarbeiter;
    }

    public static Mitarbeiter loadById(long id) {
        Mitarbeiter mitarbeiter = null;
        String sql = "SELECT * FROM mitarbeiter WHERE id=?";

        try (Connection conn = DB.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                mitarbeiter = new Mitarbeiter(rs.getLong("id"), rs.getLong("person_id"), rs.getLong("bildungstraeger_id"));
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        return mitarbeiter;
    }
}
