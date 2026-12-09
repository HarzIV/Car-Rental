package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.json.EmployeeRepository;
import carrental.controller.MenuAction;

public class EmployeeStats {

    /**
     * 
     * @param screen Screen object
     * @return Desired MenuAction
     * @throws IOException
     */
    public static MenuAction show(Screen screen) throws IOException {
        screen.clear();

        TextGraphics tg = screen.newTextGraphics();

        int row = 0;
        for (String employeeUsernames : EmployeeRepository.GetEveryEmployee()) {
            tg.putString(0, row++, employeeUsernames);
            tg.putString(4, row++, "Vermietete Autos: " + EmployeeRepository.getCarsRentedOut(employeeUsernames)); // Spalte 4 = Tabulator
            tg.putString(4, row++, "Umsatz in Euro: " + EmployeeRepository.getRevenueOfEmployee(employeeUsernames));
            row++; // Leerzeile zwischen den Mitarbeitern
        }

        screen.refresh();
        screen.readInput(); 

        return MenuAction.SHOW_EMPLOYEES;
    }
}
