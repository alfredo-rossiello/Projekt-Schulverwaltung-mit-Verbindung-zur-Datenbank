// PERSONEN IN DEM TEST DINGS ERSTELLEN
// BENUTZEROBERFLÄCHE FÜR JAVA ERSTELLEN

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class Person {
    private long id;
    private String nachname;
    private String vorname;
    private long adress_id;

    /*
    public Person() {
        this.id = 0;
        this.nachname = null;
        this.vorname = null;
    }*/

    public Person(String nachname, String vorname, long adress_id) {
        this.id = 0;
        this.nachname = nachname;
        this.vorname = vorname;
        this.adress_id = adress_id;
    }

    public Person(long id, String nachname, String vorname, long adress_id) {
        this.id = id;
        this.nachname = nachname;
        this.vorname = vorname;
        this.adress_id = adress_id;
    }

    long getId() {
        return id;
    }

    void setId(long id) {
        this.id = id;
    }

    String getNachname() {
        return nachname;
    }

    void setNachname(String nachname) {
        this.nachname = nachname;
    }

    String getVorname() {
        return vorname;
    }

    void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public long getAdress_id() {
        return adress_id;
    }

    public void setAdress_id(long adress_id) {
        this.adress_id = adress_id;
    }

    public static void createTable() {
        String statement = "CREATE TABLE IF NOT EXISTS person" +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "vorname VARCHAR(50)," +
                "nachname VARCHAR(50)," +
                "adress_id INT," +
                "FOREIGN KEY (adress_id) REFERENCES adresse(id))";


        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement)) {

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

    }

    public void save() {
        ArrayList<String> personen = new ArrayList<>();
        String sql1 = "SELECT vorname,nachname,adress_id FROM person WHERE vorname=? AND nachname=? AND adress_id=?";
        String sql2 = "INSERT INTO person (vorname,nachname,adress_id) VALUES (?,?,?)";

        boolean nachname_exists = false;
        boolean vorname_exists = false;
        boolean adresse_exists = false;



        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql1)) {

            stmt.setString(1, this.getVorname());
            stmt.setString(2, this.getNachname());
            stmt.setLong(3, this.getAdress_id());

            ResultSet rsp = stmt.executeQuery();

            while (rsp.next()) {
                personen.add(String.join(";", rsp.getString("vorname"), rsp.getString("nachname"), String.valueOf(rsp.getLong("adress_id"))));
            }


            for (String person : personen) {
                String[] arr = person.split(";");

                if (arr[0].equals(this.getVorname())) {
                    vorname_exists = true;
                }

                if (arr[1].equals(this.getNachname())) {
                    nachname_exists = true;
                }

                if (arr[2].equals(String.valueOf(this.getAdress_id()))) {
                    adresse_exists = true;
                }
            }


        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS)) {

            if (!vorname_exists || !nachname_exists || !adresse_exists) {
                stmt.setString(1, this.getVorname());
                stmt.setString(2, this.getNachname());
                stmt.setLong(3, this.getAdress_id());
                stmt.executeUpdate();

                ResultSet rsp1 = stmt.getGeneratedKeys();

                while (rsp1.next()) {
                    this.setId(rsp1.getLong("id"));
                }

            }
        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }

    @Override
    public String toString() {
        return "id: " + id + ", vorname: " + vorname + ", nachname: " + nachname + ", adress_id: " + adress_id;
    }

    public static ArrayList<Person> loadAll() {
        ArrayList<Person> person = new ArrayList<>();
        String sql = "SELECT * FROM person";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql);){

            ResultSet rsp2 = stmt.executeQuery();

            while (rsp2.next()) {
                person.add(new Person(rsp2.getLong("id"), rsp2.getString("vorname"), rsp2.getString("nachname"), rsp2.getLong("adress_id")));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }


        return person;
    }

    static Person loadByID(long id) {
        Person person = null;
        String sql = "SELECT * FROM person WHERE id=?";


        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setLong(1, id);

            ResultSet rsp2 = stmt.executeQuery();

            while (rsp2.next()) {
                person = new Person(rsp2.getLong("id"), rsp2.getString("vorname"), rsp2.getString("nachname"), rsp2.getLong("adress_id"));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return person;
    }
}


