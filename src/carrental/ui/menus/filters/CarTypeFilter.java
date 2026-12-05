package carrental.ui.menus.filters;

import com.googlecode.lanterna.SGR;

import carrental.backend.CarFilter;
import carrental.controller.AppController;
import carrental.controller.MenuAction;
import carrental.ui.containers.UIElementList;
import carrental.ui.elements.Option;
import carrental.ui.elements.StaticText;

public class CarTypeFilter extends UIElementList {
    public CarTypeFilter() {

        addElement(
            new StaticText()
                .setText("Auto Typ")
                .setModifier(SGR.BOLD)
                .setPadding(-2)
        );

        addElement(
            new Option()
                .setText("Zurück")
        );

        onEnter(() -> {
            AppController.pushAction(MenuAction.BACK);
        });
    }
}
