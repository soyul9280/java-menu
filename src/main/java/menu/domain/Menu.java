package menu.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;
import menu.message.ExceptionMessage;

public enum Menu {
    JAPANESE_FOODS(Category.JAPANESE,List.of("규동", "우동", "미소시루", "스시", "가츠동", "오니기리", "하이라이스", "라멘", "오코노미야끼")),
    KOREAN_FOODS(Category.KOREAN,List.of("김밥", "김치찌개", "쌈밥", "된장찌개", "비빔밥", "칼국수", "불고기", "떡볶이", "제육볶음")),
    CHINESE_FOODS(Category.CHINESE,List.of("깐풍기", "볶음면", "동파육", "짜장면", "짬뽕", "마파두부", "탕수육", "토마토 달걀볶음", "고추잡채")),
    ASIAN_FOODS(Category.ASIAN,List.of("팟타이", "카오 팟", "나시고렝", "파인애플 볶음밥", "쌀국수", "똠얌꿍", "반미", "월남쌈", "분짜")),
    WESTERN_FOODS(Category.WESTERN,List.of("라자냐", "그라탱", "뇨끼", "끼슈", "프렌치 토스트", "바게트", "스파게티", "피자", "파니니"));

    private final Category category;
    private final List<String> menus;

    Menu(Category category,List<String> menus) {
        this.category = category;
        this.menus = menus;
    }

    public List<String> getMenus() {
        return menus;
    }

    public Category getCategory() {
        return category;
    }

    public static boolean isInMenu(String menuName) {
        return Arrays.stream(values())
                .anyMatch(menu -> menu.getMenus().contains(menuName));
    }

    public static Menu pickCategoryMenu(Category category) {
        return Arrays.stream(values())
                .filter(menu -> menu.getCategory().equals(category))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException(ExceptionMessage.INVALID_CATEGORY.message()));

    }

    public String pickOneMenu() {
        List<String> menuNames = this.getMenus();
        return Randoms.shuffle(menuNames).get(0);
    }


}
