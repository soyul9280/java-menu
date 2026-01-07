package menu.domain;

import java.util.List;
import menu.message.ExceptionMessage;

public class Crews {
    private static final int MAX_COUNT = 5;
    private final List<Crew> crewList;

    public Crews(List<Crew> crewList) {
        validateMaxCount(crewList);
        this.crewList = crewList;
    }

    private void validateMaxCount(List<Crew> crewList) {
        if (crewList.size() > MAX_COUNT) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
    }
}
