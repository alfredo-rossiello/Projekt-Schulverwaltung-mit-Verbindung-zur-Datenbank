// AUF DIE EINTRÄGE IN ANDEREN TABELLEN ZUGREIFEN UM ZUSEHEN IN WELCHE KLASSE
// DIESER SCHUELER GEHT UND DEN NAMEN DIESER PERSON HERAUSFINDEN ZU KÖNNEN
// -> JOIN ABFRAGE AUF TABELLEN AUSFÜHREN
// PERSONENDATEN() DER MIR ÜBER DIE LOADBYID() IN PERSON AUF DEN EINTRAG ZUGREIFEN KANN
// CREATE STATEMENT AUßERHALB DER SAVE() METHODE DEFINIEREN
// TRY-WITH-STATEMENT FÜR ALLE AUTOCLOSEABLE RESSOURCEN VERWENDEN


import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.Connection;

public class Schueler {
    private long id;
    private long person_id;
    private long schulklasse_id;

    public Schueler(long person_id, long schulklasse_id) {
        this.id = 0;
        this.person_id = person_id;
        this.schulklasse_id = schulklasse_id;
    }

    public Schueler(long id, long person_id, long schulklasse_id) {
        this.id = id;
        this.person_id = person_id;
        this.schulklasse_id = schulklasse_id;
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

    public long getSchulklasse_id() {
        return schulklasse_id;
    }

    public void setSchulklasse_id(long schulklasse_id) {
        this.schulklasse_id = schulklasse_id;
    }

    public static void createTable () {
        String statement = "CREATE TABLE IF NOT EXISTS schueler" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "person_id INT," +
                "schulklasse_id INT," +
                "FOREIGN KEY (schulklasse_id) REFERENCES schulklasse(id)," +
                "FOREIGN KEY (person_id) REFERENCES person(id))";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement)) {

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    public void save() {
        ArrayList<Schueler> schueler = new ArrayList<>();
        String sql1 = "SELECT person_id,schulklasse_id FROM schueler WHERE person_id=? AND schulklasse_id=?";
        String sql2 = "INSERT INTO schueler (person_id, schulklasse_id) VALUES (?, ?)";


        boolean person_id_exists = false;
        boolean schulklasse_id_exists = false;

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql1)) {

            stmt.setLong(1, this.getPerson_id());
            stmt.setLong(2, this.getSchulklasse_id());

            ResultSet rsSchueler = stmt.executeQuery();

            if (rsSchueler.next()){
                schueler.add(new Schueler(rsSchueler.getLong("person_id"), rsSchueler.getLong("schulklasse_id")));
            }


            for (Schueler value : schueler) {
                if (value.getPerson_id() == this.getPerson_id()) {
                    person_id_exists = true;
                }

                if (value.getSchulklasse_id() == this.getSchulklasse_id()) {
                    schulklasse_id_exists = true;
                }
            }


        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS);) {

            if (!person_id_exists && !schulklasse_id_exists) {

                stmt.setLong(1, this.getPerson_id());
                stmt.setLong(2, this.getSchulklasse_id());
                stmt.executeUpdate();

                ResultSet rsS = stmt.getGeneratedKeys();

                if (rsS.next()) {
                    this.setId(rsS.getLong("id"));
                }

            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }


    @Override
    public String toString() {
        return "id: " + id + ", person id: " + person_id + ", schulklasse_id: " + schulklasse_id;
    }

    public static ArrayList<Schueler> loadAll() {
        ArrayList<Schueler> schueler = new ArrayList<>();
        String sql = "SELECT * FROM schueler";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            ResultSet rsS1 = stmt.executeQuery();

            while (rsS1.next()) {
                schueler.add(new Schueler(rsS1.getLong("id"), rsS1.getLong("person_id"), rsS1.getLong("schulklasse_id")));
            }

        } catch (NullPointerException | SQLException e) {
            e.fillInStackTrace();
        }

        return schueler;
    }

    public static Schueler loadById(long id) {
        Schueler schueler = null;

        String sql = "SELECT * FROM schueler WHERE id=?";

        try (Connection conn = DB.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                schueler = new Schueler(rs.getLong("id"), rs.getLong("person_id"), rs.getLong("schulklasse_id"));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return schueler;
    }
}
