import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
/// 1. JEDEN TRY BLOCK SO UMSCHREIBEN DAS KEIN FINALLY BLOCK MEHR BENÖTIGT WIRD
// DAS IST MIT DEM TRY-WITH-RECOURCES STATMENT MÖGLICH --> GROK UM HILFE FRAGEN

/// 2. BEI DER ÜBERPRÜFUNG OB ES DIE DATEN BEREITS IN DER DATENBANK GIBT MIT EINEM SELECT STATEMENT
/// ERSETZTEN UND NICHT DEN GESAMTEN INHALT DER DATENBANK IN EIN ARRAY SPEICHERN
// UND UNTERANDEREM DIE PRÜFUNG BEIM BILUDNGSTRAEGER NICHT NUR AUF DEN NAMEN BESCHRÄNKEN SONDERN AUCH AUF DIE ADRESSE ERWEITERN

// INNERHALB EINER STATIC METHODE IST DAS THIS KEYWORD NICHT VERFÜGBAR!!!

public class Adresse {
    private long id;
    private String strasse;
    private String postleitzahl;
    private String ort;

    public Adresse(String strasse, String postleitzahl, String ort) {
        this.id = 0;
        this.strasse = strasse;
        this.postleitzahl = postleitzahl;
        this.ort = ort;
    }

    public Adresse(long id, String strasse, String postleitzahl, String ort) {
        this.id = id;
        this.strasse = strasse;
        this.postleitzahl = postleitzahl;
        this.ort = ort;
    }


    public void setId (long id) {
        this.id = id;
    }

    public long getId() {
        return this.id;
    }

    public String getStrasse() {
        return strasse;
    }

    public void setStrasse(String strasse) {
        this.strasse = strasse;
    }

    public String getPostleitzahl() {
        return postleitzahl;
    }

    public void setPostleitzahl(String postleitzahl) {
        this.postleitzahl = postleitzahl;
    }

    public String getOrt() {
        return ort;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }


    public static void createTable() {
        String statement = "CREATE TABLE IF NOT EXISTS adresse " +
                "(id INT AUTO_INCREMENT PRIMARY KEY," +
                "strasse VARCHAR(50)," +
                "postleitzahl VARCHAR(50)," +
                "ort VARCHAR(50))";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(statement)) {

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

    }


    public void save() {
        ArrayList<String> sa = new ArrayList<>();
        String sql1 = "SELECT strasse,postleitzahl,ort FROM adresse WHERE strasse=? AND postleitzahl=? AND ort=?";
        String sql2 = "INSERT INTO adresse (strasse, postleitzahl, ort) VALUES (?, ?, ?)";

        boolean strasse_exists = false;
        boolean plz_exists = false;
        boolean ort_exists = false;

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql1)){
            // ALLE DATEN AUS DER TABELLE AUSLESEN UND IN EINER ARRAYLIST SPEICHERN

            stmt.setString(1, this.getStrasse());
            stmt.setString(2, this.getPostleitzahl());
            stmt.setString(3, this.getOrt());

            ResultSet selData = stmt.executeQuery();

            while (selData.next()) {
                sa.add(String.join(";", String.valueOf(selData.getString("strasse")), String.valueOf(selData.getString("postleitzahl")), String.valueOf(selData.getString("ort"))));
            }

            stmt.close();

            for (String s : sa) {
                String[] a = s.split(";");

                if (a[0].equals(this.getStrasse())) {
                    strasse_exists = true;
                }

                if (a[1].equals(this.getPostleitzahl())) {
                    plz_exists = true;
                }

                if (a[2].equals(this.getOrt())) {
                    ort_exists = true;
                }
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }


        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS)){

            if (!ort_exists || !plz_exists || !strasse_exists) {

                stmt.setString(1, this.getStrasse());
                stmt.setString(2, this.getPostleitzahl());
                stmt.setString(3, this.getOrt());
                stmt.executeUpdate();

                ResultSet rsa1 = stmt.getGeneratedKeys();

                while (rsa1.next()) {
                    this.setId(rsa1.getLong("id"));
                }
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }


    @Override
    public String toString() {
        return "id: " + id + ", strasse:" + strasse + ", plz:" + postleitzahl + ", ort:" + ort;
    }

    // ALLE DATEN IN DER TABELLE ADRESSE WERDEN GELADEN
    public static ArrayList<Adresse> loadAll() {
        ArrayList<Adresse> adressen = new ArrayList<>();
        String sql = "SELECT * FROM adresse";

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            ResultSet selAdr = stmt.executeQuery();

            while (selAdr.next()) {
                adressen.add(new Adresse(selAdr.getLong("id"), selAdr.getString("strasse"), selAdr.getString("postleitzahl"), selAdr.getString("ort")));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return adressen;

    }


    // DIE ADRESSEN WERDEN ANHAND DER ID ABGERUFEN
    public static Adresse loadByID(long id) {
        String sql = "SELECT * FROM adresse where id=?";
        Adresse adressById = null;

        try (Connection conn = DB.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setLong(1, id);

            ResultSet adressId = stmt.executeQuery();

            while (adressId.next()) {
                adressById = new Adresse(adressId.getLong("id"), adressId.getString("strasse"), adressId.getString("postleitzahl"), adressId.getString("ort"));
            }

        } catch (SQLException e) {
            e.fillInStackTrace();
        }

        return adressById;
    }
}