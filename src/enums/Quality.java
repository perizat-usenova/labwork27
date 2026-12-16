package enums;

public enum Quality {
    NORMAL("Нормальное", 1.2),
    SLIGHTLY_SPOILED("Слегка испорчен", 0.95),
    HALF_SPOILED("Испортилась половина", 0.55),
    ALMOST_GONE("Почти весь пропал", 0.25),
    RUINED("Испорчен в хлам", 0.1);

    private String title;
    private double coefficient;

    Quality(String title, double coefficient) {
        this.title = title;
        this.coefficient = coefficient;
    }

    public String getTitle() {
        return title;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public Quality worse(){
        Quality[] all = values();
        return all[Math.min(ordinal() + 1, all.length -1)];
    }
}

