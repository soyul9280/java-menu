package menu.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecommendResult {
    private List<String> resultCategory= new ArrayList<>();
    private Map<String, List<String>> crewAndResult = new HashMap<>();

    public void addResultCategory(List<Category> categories) {
        for (Category category : categories) {
            resultCategory.add(category.getKoreanName());
        }
    }

    public void addCrewAndResult(Map<String, List<String>> result) {
        crewAndResult.putAll(result);
    }

    public List<String> getResultCategory() {
        return resultCategory;
    }

    public Map<String, List<String>> getCrewAndResult() {
        return crewAndResult;
    }
}
