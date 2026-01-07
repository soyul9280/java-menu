package menu.domain;

import java.util.Objects;
import menu.message.ExceptionMessage;

public class Crew {
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 4;

    private final String name;

    public Crew(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
        if (name.length() < MIN_NAME_LENGTH || name.length()>MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CREW.message());
        }
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Crew crew = (Crew) o;
        return Objects.equals(name, crew.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
