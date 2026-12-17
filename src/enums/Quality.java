package enums;

import model.Goods;

public enum Quality {
    NORMAL("Нормальное", 1.2) {
        @Override
        public void worsen(Goods goods) {
            goods.setQuality(SLIGHTLY_SPOILED);
        }
    },

    SLIGHTLY_SPOILED("Слегка испорчен", 0.95) {
        @Override
        public void worsen(Goods goods) {
            goods.setQuality(HALF_SPOILED);
        }
    },

    HALF_SPOILED("Испортилась половина", 0.55) {
        @Override
        public void worsen(Goods goods) {
            goods.setQuality(ALMOST_GONE);
        }
    },

    ALMOST_GONE("Почти весь пропал", 0.25) {
        @Override
        public void worsen(Goods goods) {
            goods.setQuality(RUINED);

        }
    },
    RUINED("Испорчен в хлам", 0.1) {
        @Override
        public void worsen(Goods goods) {
        }
    };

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

    public abstract void worsen(Goods goods);
}

