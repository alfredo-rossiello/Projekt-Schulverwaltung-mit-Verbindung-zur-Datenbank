import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;


public class Bildungstraeger {
    private long id;
    private String name;
    private long adress_id;

    public Bildungstraeger (String name, long adress_id) {
        this.id = 0;
        this.name = name;
        this.adress_id = adress_id;
    }

    public Bildungstraeger(long id, String name, long adress_id) {
        this.id = id;
        this.name = name;
        this.adress_id = adress_id;
    }

    public long getAdress_id() {
        return adress_id;
    }

    public void setAdress_id(long adress_id) {
        this.adress_id = adress_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public static void createTable() {
        String statement = "CREATE TABLE IF NOT EXISTS bildungstraeger" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(50)," +
                "adress_id INT," +
                "FOREIGN KEY (adress_id) REFERENCES adresse(id))";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement);){


            stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    public void save() {
        ArrayList<String> bs = new ArrayList<>();
        String sql1 = "SELECT name,adress_id FROM bildungstraeger WHERE name=? AND adress_id=?";
        String sql2 = "INSERT INTO bildungstraeger (name, adress_id) VALUES (?, ?)";

        boolean name_exists = false;
        boolean adress_exists = false;


        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql1)){

            stmt.setString(1, this.getName());
            stmt.setLong(2, this.getAdress_id());


            ResultSet biuldData = stmt.executeQuery();

            while (biuldData.next()) {
                bs.add(String.join(";", biuldData.getString("name"), String.valueOf(biuldData.getLong("adress_id"))));
            }

            // DIE PRÜFUNG KANN AUCH PER SQL STATEMENT AUSGEFÜHRT WERDEN UM DAS PROGRAMM SCHNELLER ZU MACHEN!!!!!!!
            for (String s : bs) {
                String[] b = s.split(";");

                if (b[0].equals(this.getName())) {
                    name_exists = true;
                }

                if (b[1].equals(String.valueOf(this.getAdress_id()))) {
                    adress_exists = true;
                }
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS);){

            if (!name_exists || !adress_exists) {

                stmt.setString(1, this.getName());
                stmt.setLong(2, this.getAdress_id());
                stmt.executeUpdate();

                ResultSet rsb1 = stmt.getGeneratedKeys();

                while (rsb1.next()) {
                    this.setId(rsb1.getLong(1));
                }
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

    }


    @Override
    public String toString() {
        return "id: " + id + ", name: " + name + ", adress_id: " + adress_id;
    }

    /// HIER WERDEN DIE GESAMTEN BILDUNGSTRAEGER GELADEN!!!
    public static ArrayList<Bildungstraeger> loadAll() {
        ArrayList<Bildungstraeger> bildungstraeger = new ArrayList<>();
        String sql = "SELECT * FROM bildungstraeger";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql);){

            ResultSet selBuild = stmt.executeQuery();

            while (selBuild.next()) {
                bildungstraeger.add(new Bildungstraeger(selBuild.getLong("id"), selBuild.getString("name"), selBuild.getLong("adress_id")));
            }

        } catch (Exception e) {
            e.fillInStackTrace();
        }

        return bildungstraeger;
    }


    /// HIER WIRD EIN BESTIMMTER BILDUNGSTRAEGER GELADEN!!!
    public static Bildungstraeger loadByID(long id) {

        Bildungstraeger buildById = null;

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM bildungstraeger WHERE id=?")){

            stmt.setLong(1, id);

            ResultSet build_id = stmt.executeQuery();

            while (build_id.next()) {
                buildById = new Bildungstraeger(build_id.getLong("id"), build_id.getString("name"), build_id.getLong("adress_id"));
            }

        } catch (Exception e) {
            e.fillInStackTrace();
        }

        return buildById;
    }
}
