// ICH MÖCHTE DANN NOCH LOGGING PROBIEREN (FEHLER SUCHE)
// DIE ART WIE ICH DIE FREMDSCHLÜSSEL BEZIEHUNGEN ÜBERGEBE IST NICHT GERADE OPTIMAL
// BEI DER EINGABE SOLLTE ICH DIE ADRESSE Z.B EINGEBEN KÖNNEN UND DARÜBER DANN AUF DIEF REMDSCHLÜSSEL ZUGREIFEN KÖNNEN bzw prüfen ob es diese beziehung überhaupt gibt

public class Test {
    public static void main(String[] args) {

        Adresse.createTable();
        Bildungstraeger.createTable();
        Schule.createTable();
        Schulklasse.createTable();
        Person.createTable();
        Schueler.createTable();
        Mitarbeiter.createTable();
        Lehrer.createTable();


        System.out.println("Anlegen von Adressen:");
        //Erstellen und auslesen von adressen
        Adresse adr = new Adresse("Untere Schneckenbergstr 47", "94034", "Passau");
        Adresse adr1 = new Adresse("Am Laim 4", "94036", "Haidenhof");
        Adresse adr2 = new Adresse("Springfield 2", "56348", "Gansdorf");

        adr.save();
        adr1.save();
        adr2.save();

        System.out.println("load by id:");
        System.out.println(Adresse.loadByID(1L));
        System.out.println(Adresse.loadByID(3L));

        System.out.println("load all:");
        for(Adresse adresse: Adresse.loadAll()) {
            System.out.println(adresse);
        }

        // System.out.println(Adresse.loadByID(adr1.getId()));
        // --> GIBT KEINE ID ZURÜCK SONDERN NUR DEN STRING!
        System.out.println("------------------------");
        System.out.println("Anlegen von Bildungstraeger:");

        // EINEN OBJEKT DES BILDUNGSTRAEGERS ANLEGEN UND INFORMATIONEN HERAUS LESEN
        // HIER MUSS ICH DIE PRÜFUNG AUCH NOCH AUF DIE ADRESS_ID ERWEITERN
        Bildungstraeger b1 = new Bildungstraeger("Berufsakademie Passau", 1L);

        b1.save();

        System.out.println("load all:");
        for (Bildungstraeger value : Bildungstraeger.loadAll()) {
            System.out.println(value);
        }

        System.out.println("loadbyid:");
        System.out.println(Bildungstraeger.loadByID(1L));


        System.out.println("------------------------");
        System.out.println("Anlegen von Schulen:");
        // SCHULE OBJEKT ANLEGEN UND INFORMATIONEN HERAUS LESEN

        Schule schule1 = new Schule("IT-Schule", 1L, 1L);
        Schule schule2 = new Schule("Fremdsprachen-Schule", 1L, 1L);
        Schule schule3 = new Schule("Pflegeschule", 1L, 1L);


        schule1.save();
        schule2.save();
        schule3.save();

        for (Schule schulvalue : Schule.loadAll()) {
            System.out.println(schulvalue);
        }

        System.out.println(Schule.loadByID(1L));

        System.out.println("------------------------");
        System.out.println("Anlegen von Schulklassen:");
        // HIER WIRD EINE NEU SCHULKLASSE ANGELEGT
        Schulklasse it24 = new Schulklasse("IT24", 1);
        Schulklasse it23 = new Schulklasse("IT23", 1);
        Schulklasse it22 = new Schulklasse("IT22", 1);

        it24.save();
        it23.save();
        it22.save();

        System.out.println("Alle Klassen:");
        for (Schulklasse valSK : Schulklasse.loadAll()) {
            System.out.println(valSK);
        }

        System.out.println("spezifische Klasse:");
        System.out.println(Schulklasse.loadByID(1L));


        // PERSON SPEICHERN
        System.out.println("Person: ");
        Person person = new Person("Hans", "Maier", 1L);
        Person person1 =  new Person("Jonas", "Maier", 3L);
        Person person2 = new Person("David", "Petar", 2L);

        person.save();
        person1.save();
        person2.save();

        // HIER KANN EINE PERSON ABGERUFEN WERDEN
        System.out.println("Gesamter Content:");
        System.out.println("Der gesamte Inhalt:");
        for (Person allPerson : Person.loadAll()) {
            System.out.println(allPerson);
        }

        System.out.println("LoadBYID:");
        System.out.println(Person.loadByID(2L));

        // SCHUELER SPEICHERN
        System.out.println("Schueler:");
        Schueler schueler = new Schueler(3L, 1L);
        Schueler schueler1 = new Schueler(2L, 1L);
        Schueler schueler2 = new Schueler(1L, 2L);



        schueler.save();
        schueler1.save();
        schueler2.save();

        // AUF SCHUELER IN DB ZUGREIFEN
        System.out.println("Schueler content:");
        for (Schueler content : Schueler.loadAll()) {
            System.out.println(content);
        }

        System.out.println("loadById:");
        System.out.println(Schueler.loadById(1L));


        // MITARBEITER SPEICHERN
        System.out.println("Mitarbeiter:");
        Mitarbeiter m1 = new Mitarbeiter(2L, 1L);
        Mitarbeiter m2 = new Mitarbeiter(1L, 1L);

        m1.save();
        m2.save();

        // AUF MITARBEITER ZUGREIFEN
        System.out.println("load all");
        for (Mitarbeiter m_con : Mitarbeiter.loadAll()) {
            System.out.println(m_con);
        }

        System.out.println("load by id:");
        System.out.println(Mitarbeiter.loadById(1L));


        // LEHRER SPEICHERN
        System.out.println("Lehrer:");

        Lehrer lehrer = new Lehrer(2L, 1L);
        Lehrer lehrer1 = new Lehrer(1L, 1L);
        Lehrer lehrer2 = new Lehrer(2L, 2L);

        lehrer.save();
        lehrer1.save();
        lehrer2.save();

        // AUF LEHRER ZUGREIFEN

        System.out.println("loadAll:");
        for (Lehrer lehrerVal : Lehrer.loadAll()) {
            System.out.println(lehrerVal);
        }

        System.out.println("loadById:");
        System.out.println(Lehrer.loadById(2L));
    }

}