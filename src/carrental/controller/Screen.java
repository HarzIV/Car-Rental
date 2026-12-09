package carrental.controller;

/**
 * Identifies navigation destinations in the application.
 *
 * <p>The controller uses these values to track the active screen and
 * its navigation history. Some destinations are reserved for features
 * that are not yet connected to the navigation loop.
 */
public enum Screen {
    LOGIN,
    MAIN_MENU,
    CAR_LIST,
    CAR_DETAILS,
    FILTERS,
    BOOKING,
    BLOCKING,
    ADD_CAR,
    REMOVE_CAR,
    STATISTICS,
    FINANCIALS,
    EMPLOYEES,
    EXIT,
    CREATE_USER,
    SHOW_EMPLOYEES
}