package menu;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import menu.domain.Converter;
import menu.domain.Crew;
import menu.domain.Crews;
import menu.domain.Menu;
import menu.domain.NotEats;
import menu.domain.Recommend;
import menu.domain.RecommendResult;
import menu.view.InputView;
import menu.view.OutputView;

public class Controller {

    public Controller() {
    }

    public void run() {
        InputView.start();
        List<Crew> crews = validatedValue(() -> initCrews());
        Crews crewsAndNotEats = validatedValue(() -> initCrewsAndNotEats(crews));
        Recommend recommend = new Recommend(crewsAndNotEats);
        RecommendResult result = recommend.process();
        OutputView.printGuide();
        OutputView.printResult(result);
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

    private <T> T validatedValue(Supplier<T> method) {
        try {
            return method.get();
        } catch (IllegalArgumentException e) {
            OutputView.printError(e);
            return validatedValue(method);
        }
    }

}
