package anvdmal.haircare.calculate;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class HairFactors {

    private final Map<String, Double> typeFactors = Map.of(
            "Прямые", 1.0,
            "Волнистые", 1.1,
            "Кудрявые", 1.5,
            "Вьющиеся", 1.3
    );

    private final Map<String, Double> lengthFactors = Map.of(
            "Короткие (0-20 см)", 1.0,
            "Средние (21-40 см)", 1.2,
            "Длинные (41-60 см)", 1.5,
            "Очень длинные (61+ см)", 1.8
    );

    private final Map<String, Double> densityFactors = Map.of(
            "Редкие", 1.0,
            "Нормальные", 1.2,
            "Густые", 1.4
    );

    public double getFactor(String type, String length, String density) {
        double t = typeFactors.getOrDefault(type, 1.0);
        double l = lengthFactors.getOrDefault(length, 1.0);
        double d = densityFactors.getOrDefault(density, 1.0);
        return t * l * d;
    }
}


