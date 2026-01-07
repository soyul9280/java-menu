package menu.domain;

import java.util.List;
import menu.message.ExceptionMessage;

public class NotEats {
    private final List<String> notEatMenus;

    private NotEats(List<String> notEatMenus) {
        this.notEatMenus = notEatMenus;
    }

    public static NotEats create(List<String> notEatsNames) {
        for (String notEatsName : notEatsNames) {
            validateNotInMenu(notEatsName);
        }
        return new NotEats(notEatsNames);
    }

    private static void validateNotInMenu(String notEatsName) {
        if (Menu.notInMenu(notEatsName)) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_MENU.message());
        }
    }


}
