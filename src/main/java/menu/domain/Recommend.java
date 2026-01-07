package menu.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Recommend {
    private final Crews crews;
    private List<Category> resultCategory= new ArrayList<>();
    private List<String> resultMenu = new ArrayList<>();
    private Map<String, List<String>> crewAndResult = new HashMap<>();

    public Recommend(Crews crews) {
        this.crews = crews;
    }

    public RecommendResult process() {
        RecommendResult recommendResult = new RecommendResult();
        processCategory();
        int index =0;
        for (Crew crew : crews.getCrewList()) {
            NotEats notEats = crews.findNotEats(crew);
            processMenu(notEats,index);
            crewAndResult.put(crew.getName(), resultMenu);
        }
        recommendResult.addResultCategory(resultCategory);
        recommendResult.addCrewAndResult(crewAndResult);
        return recommendResult;
    }

    private void processMenu(NotEats notEats, int index) {
        while (true) {
            Menu pickedCategoryMenu = Menu.pickCategoryMenu(resultCategory.get(index));
            String pickedOneMenu = pickedCategoryMenu.pickOneMenu();
            if (resultMenu.contains(pickedOneMenu)) {
                continue;
            }
            if (notEats.isInNotEats(pickedOneMenu)) {
                continue;
            }
            resultMenu.add(pickedOneMenu);
            index++;
            if (resultMenu.size() == DayOfWeek.values().length) {
                break;
            }
        }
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
        long count = resultCategory.stream()
                .filter(category -> category.equals(pickCategory))
                .count();
        if (count > 2) {
            return true;
        }
        return false;
    }
}
