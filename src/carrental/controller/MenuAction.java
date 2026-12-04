package carrental.controller;

public enum MenuAction {
    LOGIN("Anmelden"),
    SHOW_CARS("Autos anzeigen"),
    FILTER("Filtern"),
    FILTER_CAR_TYPE("Auto Typ"),
    FILTER_PRICE_RANGE("Preisspanne"),
    FILTER_DATE_RANGE("Zeitraum"),
    FILTER_MOTOR_TYPE("Motor Typ"),
    FILTER_TRANSMISSION("Getriebe"),
    FILTER_RESET_ALL("Alle zurücksetzen"),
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
    CREATE_USER("Account erstellen");

    private final String label;

    MenuAction(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}