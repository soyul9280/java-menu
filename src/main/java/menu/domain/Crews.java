package menu.domain;

import java.util.List;
import java.util.Map;
import menu.message.ExceptionMessage;

public class Crews {
    private static final int MAX_COUNT = 5;
    private final List<Crew> crewList;
    private final Map<Crew, NotEats> notEats;

    public Crews(List<Crew> crewList, Map<Crew, NotEats> notEats) {
        validateMaxCount(crewList);
        this.crewList = crewList;
        this.notEats = notEats;
    }

    private void validateMaxCount(List<Crew> crewList) {
        if (crewList.size() > MAX_COUNT) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
    }

    public NotEats findNotEats(Crew crew) {
        return notEats.get(crew);
    }

    public List<Crew> getCrewList() {
        return crewList;
    }
}
