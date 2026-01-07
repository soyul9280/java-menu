package menu;

import menu.domain.Converter;
import menu.domain.Crews;
import menu.view.InputView;

public class Controller {

    public Controller() {
    }

    public void run() {
        InputView.start();
        String readNames = InputView.readCrewName();
        String readNotEats = InputView.readNotEats();
    }

}
