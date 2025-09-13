import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdresseTest {
    Adresse adr;

    @BeforeEach
    void setUp() {
        adr = new Adresse("Neuburger Str60", "94032", "Passau");
        adr.save();
    }

    @AfterEach
    void tearDown() {
        adr = null;
    }

    @Test
    void setId() {
    }

    @Test
    void getId() {
        assertNotEquals(0, adr.getId(), "Die ID darf nicht 0 sein!");
    }

    @Test
    void getStrasse() {
        assertEquals("Untere Schneckenbergstr 47", adr.getStrasse(), "Strasse stimmt nicht überein");
    }

    @Test
    void setStrasse() {
    }

    @Test
    void getPostleitzahl() {
        assertEquals("94032", adr.getPostleitzahl(), "PLZ stimmt nicht überein!");
    }

    @Test
    void setPostleitzahl() {
    }

    @Test
    void getOrt() {
    }

    @Test
    void setOrt() {
    }

    @Test
    void createTable() {
    }

    @Test
    void save() {
    }

    @Test
    void testToString() {
    }

    @Test
    void loadAll() {
    }

    @Test
    void loadByID() {
    }
}