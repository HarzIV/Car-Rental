package carrental.ui.menus.filters;

import com.googlecode.lanterna.SGR;

import carrental.backend.CarFilter;
import carrental.controller.AppController;
import carrental.controller.MenuAction;
import carrental.ui.containers.UIElementList;
import carrental.ui.elements.Option;
import carrental.ui.elements.StaticText;
import carrental.ui.elements.Tuple;
import carrental.ui.elements.UIElement;

public class TransmissionFilter extends UIElementList {
    public TransmissionFilter() {

        addElement(
            new StaticText()
                .setText("Getriebe")
                .setModifier(SGR.BOLD)
                .setPadding(-2)
        );

        for (String type : new String[]{ "Automatik", "Manuell" }) {
            addElement(
                new Option()
                    .setText(type)
                    .onEnter(() -> {
                        CarFilter.getInstance().motorType = type;
                    })
            );
        }

        addElement(
            new Option()
                .setText("Kein Filter")
                .onEnter(() -> {
                    CarFilter.getInstance().motorType = null;
                })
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