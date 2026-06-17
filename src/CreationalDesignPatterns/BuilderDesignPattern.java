package CreationalDesignPatterns;

class Cycle {
    int tyres;
    String color;
    boolean isGeared;
    boolean isBellAvail;

    public Cycle (CycleBuilder builder) {
        this.tyres = builder.tyres;
        this.color = builder.color;
        this.isGeared = builder.isGeared;
        this.isBellAvail = builder.isBellAvail;;
    }
    public int getTyres() {
        return tyres;
    }

    public String getColor() {
        return color;
    }

    public boolean isGeared() {
        return isGeared;
    }

    public boolean isBellAvail() {
        return isBellAvail;
    }

    @Override
    public String toString() {
        return "Cycle{" +
                "tyres=" + tyres +
                ", color='" + color + '\'' +
                ", isGeared=" + isGeared +
                ", isBellAvail=" + isBellAvail +
                '}';
    }

    static class CycleBuilder {
        private int tyres = 2;
        private String color = "black";
        private boolean isGeared = false;
        private boolean isBellAvail = true;

        public CycleBuilder setTyres(int tyres) {
            this.tyres = tyres;
            return this;
        }

        public CycleBuilder setColor(String color) {
            this.color = color;
            return this;
        }

        public CycleBuilder setGeared(boolean geared) {
            isGeared = geared;
            return this;
        }

        public CycleBuilder setBellAvail(boolean bellAvail) {
            isBellAvail = bellAvail;
            return this;
        }

        public Cycle build() {
            return new Cycle(this);
        }
    }
}

public class BuilderDesignPattern {
    public static void main(String[] args) {
        Cycle cycle1 = new Cycle.CycleBuilder().setTyres(3)
                .setColor("Green")
                .setGeared(true)
                .setBellAvail(true)
                .build();

        Cycle cycle2 = new Cycle.CycleBuilder().setTyres(4)
                .setColor("Yellow")
                .setGeared(false)
                .build();

        System.out.println(cycle1);
        System.out.println(cycle2);
    }
}
