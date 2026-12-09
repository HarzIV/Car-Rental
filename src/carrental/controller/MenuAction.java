package carrental.controller;

/**
 * Identifies user actions returned by the application's menus.
 * 
 * <p>Each action has a German display label returned by {@link #toString()}.
 */
public enum MenuAction {
    LOGIN("Anmelden"),
    SHOW_CARS("Autos anzeigen"),
    SHOW_MAIN_MENU("Hauptmenü öffnen"),
    SHOW_LOGS("Buchungslogs öffnen"),
    FILTER("Filtern"),
    DETAILS("Details anzeigen"),
    BOOK("Buchen"),
    BLOCK("Sperren"),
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
    
    /**
     * Returns the action's display label.
     *
     * @return the German menu label
     */
    @Override
    public String toString() {
        return label;
    }
}