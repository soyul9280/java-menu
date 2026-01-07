package menu.view;

import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private static final String NEW_LINE = System.lineSeparator();
    private static final String INPUT_GUIDE_START= "점심 메뉴 추천을 시작합니다.";
    private static final String INPUT_GUIDE_NAME= "코치의 이름을 입력해 주세요. (, 로 구분)";
    private static final String INPUT_GUIDE_NOT_EAT= "%s(이)가 못 먹는 메뉴를 입력해 주세요.";

    private InputView() {
    }

    public static void start() {
        System.out.println(INPUT_GUIDE_START+NEW_LINE);
    }

    public static String readCrewName() {
        System.out.println(INPUT_GUIDE_NAME);
        return Console.readLine();
    }

    public static String readNotEats(String crewName) {
        System.out.printf(INPUT_GUIDE_NOT_EAT+NEW_LINE,crewName);
        return Console.readLine();
    }


}
