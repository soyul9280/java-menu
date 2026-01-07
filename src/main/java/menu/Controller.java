package menu;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import menu.domain.Converter;
import menu.domain.Crew;
import menu.view.InputView;

public class Controller {

    public Controller() {
    }

    public void run() {
        InputView.start();
        List<Crew> crews = initCrews();
        Map<Crew, List<String>> crewListMap = initNotEatsByCrew(crews);
    }

    private Map<Crew,List<String>> initNotEatsByCrew(List<Crew> crews) {
        Map<Crew,List<String>> notEatsByCrew= new HashMap<>();
        for (Crew crew : crews) {
            String readNotEats = InputView.readNotEats(crew.getName());
            List<String> notEats = Converter.stringToList(readNotEats);
            notEatsByCrew.put(crew, notEats);
        }
        return notEatsByCrew;
    }

    private List<Crew> initCrews() {
        String readNames = InputView.readCrewName();
        return Converter.stringToCrewNames(readNames);
    }

}
