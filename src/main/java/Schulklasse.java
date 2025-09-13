// ICH SOLLTE DIE DATENSÄTZE AUS DER TABELLE ZIEHEN
// VIELLEICHT MUSS ICH DIE SCHUL_ID MIT DEM DATENTYPEN SCHULE VERSEHEN
// (WAS ETWAS SCHWERER IST)
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class Schulklasse {
    private long id;
    private String name;
    private long schul_id;

    public Schulklasse(String name, long schul_id) {
        this.id = 0;
        this.name = name;
        this.schul_id = schul_id;
    }

    public Schulklasse(long id, String name, long schul_id) {
        this.id = id;
        this.name = name;
        this.schul_id = schul_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSchul_id() {
        return schul_id;
    }

    public void setSchul_id(long schul_id) {
        this.schul_id = schul_id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public static void createTable() {
        String statement = "CREATE TABLE IF NOT EXISTS schulklasse" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(50)," +
                "schul_id INT," +
                "FOREIGN KEY (schul_id) REFERENCES schule(id))";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement)) {

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    // DATENSÄTZE WERDEN IN DER ERSTELLTEN TABELLE GESPEICHERT
    public void save() {
        ArrayList<String> klassen = new ArrayList<>();
        PreparedStatement stmt;
        boolean name_exists = false;
        boolean schulId_exists = false;


        try (Connection conn = DB.getConnection()){

            stmt = conn.prepareStatement("SELECT name,schul_id FROM schulklasse WHERE name=? AND schul_id=?");
            stmt.setString(1, this.getName());
            stmt.setLong(2, this.getSchul_id());


            ResultSet rssk1 = stmt.executeQuery();

            while (rssk1.next()) {
                klassen.add(String.join(";", rssk1.getString("name"), String.valueOf(rssk1.getLong("schul_id"))));
            }

            stmt.close();

            for (String arrayValue : klassen) {
                String[] arr = arrayValue.split(";");

                if (arr[0].equals(this.getName())) {
                    name_exists = true;
                }

                if (arr[1].equals(String.valueOf(this.getSchul_id()))) {
                    schulId_exists = true;
                }
            }

            if (!name_exists || !schulId_exists) {
                stmt = conn.prepareStatement("INSERT INTO schulklasse (name,schul_id) VALUES (?,?)", Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, this.getName());
                stmt.setLong(2, this.getSchul_id());
                stmt.executeUpdate();


                ResultSet rsk = stmt.getGeneratedKeys();

                while (rsk.next()) {
                    this.setId(rsk.getLong("id"));
                }

                stmt.close();
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }


    @Override
    public String toString() {
        return "id= " + id + ", name='" + name + ", schul_id=" + schul_id;
    }

    // ALLE SCHULKLASSEN AUS DER TABELLE WERDEN GELADEN
    public static ArrayList<Schulklasse> loadAll() {
        ArrayList<Schulklasse> schulklassen = new ArrayList<>();
        PreparedStatement stmt;

        try (Connection conn = DB.getConnection()){

            if (conn!=null) {
                stmt = conn.prepareStatement("SELECT * FROM schulklasse");

                ResultSet selKlasse = stmt.executeQuery();

                while (selKlasse.next()) {
                    schulklassen.add(new Schulklasse(selKlasse.getLong("id"), selKlasse.getString("name"), selKlasse.getLong("schul_id")));
                }

                stmt.close();
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return schulklassen;
    }

    // HIER KANN MAN AUF EINZELNE EINTRAEGE ZUGREIFEN
    public static Schulklasse loadByID(long id) {
        Schulklasse schulklasse = null;
        PreparedStatement stmt;

        try (Connection conn = DB.getConnection()){

            if (conn!=null) {
                stmt = conn.prepareStatement("SELECT * FROM schulklasse WHERE id=?");
                stmt.setLong(1, id);

                ResultSet selSK = stmt.executeQuery();

                while (selSK.next()) {
                    schulklasse = new Schulklasse(selSK.getLong("id"), selSK.getString("name"), selSK.getLong("schul_id"));
                }

                stmt.close();
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return schulklasse;
    }
}
