package carrental.ui.menus.filters;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;

import carrental.backend.CarFilter;
import carrental.controller.AppController;
import carrental.controller.MenuAction;
import carrental.ui.containers.UIElementList;
import carrental.ui.elements.Option;
import carrental.ui.elements.StaticText;
import carrental.ui.elements.Tuple;
import carrental.ui.elements.UIElement;

public class MotorTypeFilter extends UIElementList {
    public MotorTypeFilter() {

        addElement(
            new StaticText()
                .setText("Motor Typ")
                .setModifier(SGR.BOLD)
                .setPadding(-2)
        );

        for (String type : new String[]{ "Diesel", "Benzin", "Elektro", "Hybrid" }) {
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
