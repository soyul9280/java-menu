package menu.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import menu.message.ExceptionMessage;

public final class Converter {
    private static final String crewName = "^([가-힣]+,[가-힣]+)+$";
    public static final Pattern crewNamePattern = Pattern.compile(crewName);

    private Converter() {
    }

    public static List<Crew> stringToCrewNames(String value) {
        validateCrewNameString(value);
        return Arrays.stream(value.split(","))
                .map(name -> new Crew(name.trim()))
                .collect(Collectors.toList());
    }

    public static List<String> stringToList(String notEats) {
        return Arrays.asList(notEats.split(","));
    }

    private static void validateCrewNameString(String value) {
        Matcher matcher = crewNamePattern.matcher(value);
        if (!matcher.matches()) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
    }
}
