package menu.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import menu.message.ExceptionMessage;

public enum Category {
    JAPANESE("일식"),
    KOREAN("한식"),
    CHINESE("중식"),
    ASIAN("아시안"),
    WESTERN("양식");

    private final String koreanName;

    Category(String koreanName) {
        this.koreanName = koreanName;
    }

    public String getKoreanName() {
        return koreanName;
    }

    public static Category shuffleCategory() {
        int pickId = Randoms.pickNumberInRange(1, 5);
        return Arrays.stream(values())
                .filter(category -> category.ordinal() == pickId - 1)
                .findAny()
                .orElseThrow(()->new IllegalArgumentException(ExceptionMessage.INVALID_CATEGORY.message()));
    }
}
