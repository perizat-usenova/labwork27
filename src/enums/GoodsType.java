package enums;

public enum GoodsType {
    MEAT("мясо", 8, 15),
    DRIED_FRUITS("сухофрукты", 10, 20),
    GRAIN("зерно", 3, 7),
    FLOUR("мука", 4, 9),
    FABRIC("ткани", 12, 25),
    PAINT("краска", 15, 30);

    private String name;
    private int minFirstPrice;
    private int maxFirstPrice;

    GoodsType(String name, int minFirstPrice, int maxFirstPrice) {
        this.name = name;
        this.minFirstPrice = minFirstPrice;
        this.maxFirstPrice = maxFirstPrice;
    }

    public String getName() {
        return name;
    }

    public int getMinFirstPrice() {
        return minFirstPrice;
    }

    public int getMaxFirstPrice() {
        return maxFirstPrice;
    }
}
