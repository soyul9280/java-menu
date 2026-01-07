package menu.domain;

import java.awt.Menu;
import java.util.List;
import java.util.Map;
import menu.message.ExceptionMessage;

public class Crews {
    private static final int MAX_COUNT = 5;
    private final List<Crew> crewList;
    private final Map<Crew, List<Menu>> notEats;

    public Crews(List<Crew> crewList, Map<Crew, List<Menu>> notEats) {
        validateMaxCount(crewList);
        this.crewList = crewList;
        this.notEats = notEats;
    }

    private void validateMaxCount(List<Crew> crewList) {
        if (crewList.size() > MAX_COUNT) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
    }
}
