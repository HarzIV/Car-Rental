package carrental.controller;

public enum MenuAction {
    LOGIN("Anmelden"),
    SHOW_CARS("Autos anzeigen"),
    FILTER("Filtern"),
    DETAILS("Details anzeigen"),
    BOOK("Buchen"),
    ADD_CAR("Auto hinzufügen"),
    REMOVE_CAR("Auto entfernen"),
    FINANCES("Finanzen"),
    STATS("Statistiken"),
    EMPLOYEES("Mitarbeiter"),
    BACK("Zurück"),
    LOGOUT("Abmelden"),
    QUIT("Beenden"),
    CREATE_USER("Account erstellen"),
    SHOW_EMPLOYEES("Mitarbeiter auswerten");

    private final String label;

    MenuAction(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}