import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class Schule {
    private long id;
    private String name;
    private long adress_id;
    private long bildungstraeger_id;

    public Schule (String name, long adress_id, long bildungstraeger_id) {
        this.id = 0;
        this.name = name;
        this.adress_id = adress_id;
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public Schule(long id, String name, long adress_id, long bildungstraeger_id) {
        this.id = id;
        this.name = name;
        this.adress_id = adress_id;
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getAdress_id() {
        return adress_id;
    }

    public void setAdress_id(long adress_id) {
        this.adress_id = adress_id;
    }

    public long getBildungstraeger_id() {
        return bildungstraeger_id;
    }

    public void setBildungstraeger_id(long bildungstraeger_id) {
        this.bildungstraeger_id = bildungstraeger_id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public static void createTable() {
        String statement = "CREATE TABLE IF NOT EXISTS schule" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(50)," +
                "adress_id INT," +
                "bildungstraeger_id INT," +
                "FOREIGN KEY (adress_id) REFERENCES adresse(id)," +
                "FOREIGN KEY (bildungstraeger_id) REFERENCES bildungstraeger(id))";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement)){

             stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    public void save() {
        ArrayList<String> s_value = new ArrayList<>();
        String sql1 = "SELECT name, adress_id, bildungstraeger_id from schule where name=? AND adress_id=? AND bildungstraeger_id=?";
        String sql2 = "INSERT INTO schule (name, adress_id, bildungstraeger_id) VALUES (?,?,?)";

        boolean nameExists = false;
        boolean adressExists = false;
        boolean bildtraegExists = false;

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql1)){
            // SELECT STATEMENT
            stmt.setString(1, this.getName());
            stmt.setLong(2, this.getAdress_id());
            stmt.setLong(3, this.getBildungstraeger_id());

            ResultSet scoolValues = stmt.executeQuery();

            while (scoolValues.next()) {
                s_value.add(String.join(";", scoolValues.getString("name"), String.valueOf(scoolValues.getLong("adress_id")), String.valueOf(scoolValues.getLong("bildungstraeger_id"))));
            }

            for (String value : s_value) {
                String[] arr = value.split(";");


                if (this.getName().equals(arr[0])) {
                    nameExists = true;
                }

                if (this.getAdress_id() == Long.parseLong(arr[1])) {
                    adressExists = true;
                }

                if (this.getBildungstraeger_id() == Long.parseLong(arr[2])) {
                    bildtraegExists = true;
                }

            }




        } catch (SQLException e) {
            e.fillInStackTrace();
        }



        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS)) {

            if (!nameExists || !adressExists || !bildtraegExists) {
                // HIER WRID DER NEU EINTRAG GETÄTIGT AUßER ES GIBT IHN NICHT
                stmt.setString(1, this.getName());
                stmt.setLong(2, this.getAdress_id());
                stmt.setLong(3, this.getBildungstraeger_id());
                stmt.executeUpdate();

                ResultSet rss1 = stmt.getGeneratedKeys();

                while (rss1.next()) {
                    this.setId(rss1.getLong("id"));
                }

            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name + ", adress_id: " + adress_id + ", bildungstraeger_id:" + bildungstraeger_id;
    }

    public static ArrayList<Schule> loadAll() {
        ArrayList<Schule> schule = new ArrayList<>();
        String sql = "SELECT * FROM schule";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            ResultSet rss2 = stmt.executeQuery();

            while (rss2.next()) {
                schule.add(new Schule(rss2.getLong("id"), rss2.getString("name"), rss2.getLong("adress_id"), rss2.getLong("bildungstraeger_id")));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return schule;
    }

    public static Schule loadByID(long id) {
        Schule schule = null;
        String sql = "SELECT * FROM schule where id=?";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rss3 = stmt.executeQuery();

            while (rss3.next()) {
                schule = new Schule(rss3.getLong("id"), rss3.getString("name"), rss3.getLong("adress_id"), rss3.getLong("bildungstraeger_id"));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return schule;
    }
}
