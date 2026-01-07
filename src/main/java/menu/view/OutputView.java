package menu.view;

import java.util.List;
import java.util.Map;
import menu.domain.RecommendResult;

public final class OutputView {
    private static final String NEW_LINE = System.lineSeparator();
    private static final String ERROR_FORMAT = "[ERROR]";
    private static final String DAYOFWEEK = "[ 구분 | 월요일 | 화요일 | 수요일 | 목요일 | 금요일 ]";
    private static final String RESULT = "메뉴 추천 결과입니다.";
    private static final String RESULT_END = "추천을 완료했습니다.";
    private static final String CATEGORY_GUIDE = "[ 카테고리 | ";
    private static final String NAME_GUIDE = "[ %s | ";
    private static final String END_GUIDE = " ]";
    private static final String SPLIT = " | ";

    private OutputView() {
    }

    public static void printGuide() {
        System.out.print(NEW_LINE);
        System.out.println(RESULT);
        System.out.println(DAYOFWEEK);
    }

    public static void printResult(RecommendResult result) {
        String joinCategory = String.join(SPLIT, result.getResultCategory());
        System.out.println(CATEGORY_GUIDE + joinCategory + END_GUIDE);
        Map<String, List<String>> crewAndResult = result.getCrewAndResult();
        for (String crewName : crewAndResult.keySet()) {
            String joinMenus = String.join(SPLIT, crewAndResult.get(crewName));
            System.out.printf(NAME_GUIDE+joinMenus+END_GUIDE,crewName);
            System.out.print(NEW_LINE);
        }
        System.out.print(NEW_LINE);
        System.out.println(RESULT_END);
    }

    public static void printError(IllegalArgumentException e) {
        System.out.println(ERROR_FORMAT + e.getMessage() + NEW_LINE);
    }
}
