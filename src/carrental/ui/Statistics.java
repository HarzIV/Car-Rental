package carrental.ui;

import java.io.IOException;

import carrental.backend.json.AdminRepository;
import carrental.controller.MenuAction;
import carrental.ui.menus.InfoBox;
import com.googlecode.lanterna.screen.Screen;

public class Statistics {

    /**
     * This method shows financial statistics and other depending on the given role
     * @param screen Screen object
     * @return Desired MenuAction
     * @throws IOException
     */
    public static MenuAction show(Screen screen) throws IOException {
        InfoBox.show(screen, "Autovermietung - Statistiken", "Umsatz: " + AdminRepository.getTotalRevenue() + " €");

        return MenuAction.BACK;
    }
}