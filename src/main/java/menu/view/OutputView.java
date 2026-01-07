package menu.view;

public final class OutputView {
    private static final String NEW_LINE = System.lineSeparator();
    private static final String ERROR_FORMAT = "[ERROR]";
    private static final String _DELIMITER = ", ";
    private static final String RESULT = "메뉴 추천 결과입니다.";

    private OutputView() {
    }
    public static void printError(IllegalArgumentException e) {
        System.out.println(ERROR_FORMAT + e.getMessage() + NEW_LINE);
    }
}
