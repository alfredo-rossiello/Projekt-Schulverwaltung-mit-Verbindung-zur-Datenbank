// MÖCHTE DAS MIT DEM LOGGING VERSTEHEN UND AUCH ANWENDEN!!!
// DAS RESULTSET SCHLIE?T SICH AUTOMATISCH WENN DIE SQL ANWEISUNG GESCHLOSSEN WIRD

import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.Connection;

public class Lehrer {
    private long id;
    private long person_id;
    private long schul_id;

    public Lehrer (long person_id, long schul_id) {
        this.id = 0;
        this.person_id = person_id;
        this.schul_id = schul_id;
    }

    public Lehrer (long id, long person_id, long schul_id) {
        this.id = id;
        this.person_id = person_id;
        this.schul_id = schul_id;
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

    public long getSchul_id() {
        return schul_id;
    }

    public void setSchul_id(long schul_id) {
        this.schul_id = schul_id;
    }

    public static void createTable() {
        String sql = "CREATE TABLE if NOT EXISTS lehrer" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "person_id INT," +
                "schul_id INT," +
                "FOREIGN KEY (person_id) REFERENCES person(id)," +
                "FOREIGN KEY (schul_id) REFERENCES schule(id))";

        try (Connection conn = DB.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }
    }

    public void save() {
        ArrayList<Lehrer> lehrer = new ArrayList<>();

        String sql1 = "SELECT person_id,schul_id FROM lehrer WHERE person_id=? AND schul_id=?";
        String sql2 = "INSERT INTO lehrer (person_id,schul_id) VALUES (?,?)";

        boolean person_exists = false;
        boolean schule_exists = false;

        try (Connection conn = DB.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql1)) {

            stmt.setLong(1, this.getPerson_id());
            stmt.setLong(2, this.getSchul_id());

            ResultSet rs1 = stmt.executeQuery();

            while (rs1.next()) {
                lehrer.add(new Lehrer(rs1.getLong("person_id"), rs1.getLong("schul_id")));
            }

            for (Lehrer l_val : lehrer) {
                if (l_val.getPerson_id() == this.getPerson_id()) {
                    person_exists = true;
                }

                if (l_val.getPerson_id() == this.getPerson_id()) {
                    schule_exists = true;
                }
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        try (Connection conn = DB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS)) {

            if (!person_exists | !schule_exists) {
                stmt.setLong(1, this.getPerson_id());
                stmt.setLong(2, this.getSchul_id());
                stmt.executeUpdate();

                ResultSet rs2 = stmt.getGeneratedKeys();

                if (rs2.next()) {
                    this.setId(rs2.getLong("id"));
                }
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }
    }

    @Override
    public String toString() {
        return "id: " + id + ", person_id: " + person_id + ", schul_id: " + schul_id;
    }

    public static ArrayList<Lehrer> loadAll() {
        ArrayList<Lehrer> lehrer = new ArrayList<>();

        String sql = "SELECT * FROM lehrer";

        try (Connection conn = DB.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lehrer.add(new Lehrer(rs.getLong("id"), rs.getLong("person_id"), rs.getLong("schul_id")));
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        return lehrer;
    }


    public static Lehrer loadById(long id) {
        Lehrer lehrer = null;
        String sql = "SELECT * FROM lehrer WHERE id=?";

        try(Connection conn = DB.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                lehrer = new Lehrer(rs.getLong("id"), rs.getLong("person_id"), rs.getLong("schul_id"));
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        return lehrer;
    }
}