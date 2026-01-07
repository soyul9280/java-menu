package menu.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Recommend {
    private final Crews crews;
    private List<Category> resultCategory= new ArrayList<>();
    private Map<String, List<String>> crewAndResult = new HashMap<>();

    public Recommend(Crews crews) {
        this.crews = crews;
    }

    public RecommendResult process() {
        RecommendResult recommendResult = new RecommendResult();
        processCategory();
        for (int i = 0; i < DayOfWeek.values().length; i++) {
            Category todayCategory = resultCategory.get(i);
            List<Crew> crewList = crews.getCrewList();
            for (Crew crew : crewList) {
                List<String> resultMenu = crewAndResult.computeIfAbsent(crew.getName(), k -> new ArrayList<>());
                NotEats notEats = crews.findNotEats(crew);
                processMenu(notEats,resultMenu,todayCategory);
                crewAndResult.put(crew.getName(), resultMenu);
            }
        }
        recommendResult.addResultCategory(resultCategory);
        recommendResult.addCrewAndResult(crewAndResult);
        return recommendResult;
    }

    private void processMenu(NotEats notEats,List<String> resultMenu,Category todayCategory) {
        while (true) {
            Menu pickedCategoryMenu = Menu.pickCategoryMenu(todayCategory);
            String pickedOneMenu = pickedCategoryMenu.pickOneMenu();
            if (resultMenu.contains(pickedOneMenu)) {
                continue;
            }
            if (notEats.isInNotEats(pickedOneMenu)) {
                continue;
            }
            resultMenu.add(pickedOneMenu);
            break;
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
        return count > 2;
    }
}
