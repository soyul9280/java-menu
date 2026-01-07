package menu.domain;

import java.util.ArrayList;
import java.util.List;

public class Recommend {
    private final Crews crews;
    private List<Category> resultCategory= new ArrayList<>();

    public Recommend(Crews crews) {
        this.crews = crews;
    }

    public void process(Crews crews) {
        processCategory();

    }

    private void processCategory() {
        while (true) {
            Category category = Category.shuffleCategory();
            if (hasCategoryMaxCount(resultCategory,category)) {
                continue;
            }
            resultCategory.add(category);
            if (resultCategory.size() == DayOfWeek.values().length) {
                break;
            }
        }
    }

    private boolean hasCategoryMaxCount(List<Category> resultCategory,Category pickCategory) {
        Long count = resultCategory.stream()
                .filter(category -> category.equals(pickCategory))
                .count();
        if (count.intValue() > 2) {
            return true;
        }
        return false;
    }
}
