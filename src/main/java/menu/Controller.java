package menu;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import menu.domain.Converter;
import menu.domain.Crew;
import menu.domain.Crews;
import menu.domain.Menu;
import menu.domain.NotEats;
import menu.view.InputView;

public class Controller {

    public Controller() {
    }

    public void run() {
        InputView.start();
        List<Crew> crews = initCrews();
        Crews crewsAndNotEats = initCrewsAndNotEats(crews);
    }

    private Crews initCrewsAndNotEats(List<Crew> crews) {
        Map<Crew,NotEats> notEatsByCrew= new HashMap<>();
        for (Crew crew : crews) {
            String readNotEats = InputView.readNotEats(crew.getName());
            List<String> notEatNames = Converter.stringToList(readNotEats);
            NotEats notEats = NotEats.create(notEatNames);
            notEatsByCrew.put(crew, notEats);
        }
        return new Crews(crews, notEatsByCrew);
    }

    private List<Crew> initCrews() {
        String readNames = InputView.readCrewName();
        return Converter.stringToCrewNames(readNames);
    }

}
