package menu.message;

public enum ExceptionMessage {
    INVALID_CREW("코치 이름을 잘못 입력하였습니다."),
    INVALID_CATEGORY("알맞은 카테고리가 없습니다.."),
    INVALID_MENU("메뉴 이름을 잘못 입력하였습니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}

